package integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.core.type.TypeReference;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.UUID;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import tk.project.wallet.dto.ErrorResponse;
import tk.project.wallet.dto.WalletCreateDto;
import tk.project.wallet.dto.WalletInfoDto;
import tk.project.wallet.entity.WalletEntity;
import tk.project.wallet.exception.WalletNotFoundException;

class WalletIntegrationTest extends BaseIntegrationTest {

  @Value("${app.controller.endpoints.wallets}")
  private String walletPath;

  @Test
  @SneakyThrows
  void createWallet() {
    // GIVEN
    BigDecimal expectedAmount = BigDecimal.valueOf(1234.45465);
    WalletCreateDto walletCreateDto = new WalletCreateDto(expectedAmount);

    // WHEN
    String result =
        mockMvc
            .perform(
                post(walletPath)
                    .contentType("application/json")
                    .content(objectMapper.writeValueAsString(walletCreateDto)))
            .andDo(print())
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

    UUID actualWalletId =
        objectMapper.readValue(result, new TypeReference<Map<String, UUID>>() {}).get("walletId");

    // THEN
    WalletEntity actualWallet = walletRepository.findById(actualWalletId).get();
    BigDecimal actualAmount = actualWallet.getAmount();
    assertEquals(
        expectedAmount.setScale(5, RoundingMode.HALF_UP),
        actualAmount.setScale(5, RoundingMode.HALF_UP));
  }

  @Test
  @SneakyThrows
  void getWallet() {
    // GIVEN
    WalletEntity existingWallet = new WalletEntity();
    existingWallet.setAmount(BigDecimal.valueOf(1234544.45465));
    walletRepository.save(existingWallet);

    // WHEN
    String result =
        mockMvc
            .perform(get(walletPath + "/" + existingWallet.getId()).contentType("application/json"))
            .andDo(print())
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    WalletInfoDto actualWallet = objectMapper.readValue(result, WalletInfoDto.class);

    // THEN
    assertEquals(existingWallet.getId(), actualWallet.getId());
    assertEquals(
        existingWallet.getAmount().setScale(5, RoundingMode.HALF_UP),
        actualWallet.getAmount().setScale(5, RoundingMode.HALF_UP));
  }

  @Test
  @SneakyThrows
  void getWalletFailedIfWalletNotFound() {
    // WHEN
    String result =
        mockMvc
            .perform(get(walletPath + "/" + UUID.randomUUID()).contentType("application/json"))
            .andDo(print())
            .andExpect(status().isNotFound())
            .andReturn()
            .getResponse()
            .getContentAsString();

    ErrorResponse errorResponse = objectMapper.readValue(result, ErrorResponse.class);

    // THEN
    assertEquals(WalletNotFoundException.class.getSimpleName(), errorResponse.getExceptionName());
  }
}

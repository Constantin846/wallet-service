package integration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import lombok.SneakyThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import tk.project.wallet.dto.ErrorResponse;
import tk.project.wallet.dto.WalletOperationDto;
import tk.project.wallet.entity.WalletEntity;
import tk.project.wallet.enums.OperationType;
import tk.project.wallet.exception.NotEnoughWalletAmountException;
import tk.project.wallet.exception.WalletNotFoundException;

class WalletOperationIntegrationTest extends BaseIntegrationTest {

  @Value("${app.controller.endpoints.wallet-operations}")
  private String walletOperationPath;

  private WalletEntity existingWallet;

  @Test
  @SneakyThrows
  void makeOperationDeposit() {
    // GIVEN
    saveExistingWallet();
    WalletOperationDto walletOperationDto =
        new WalletOperationDto(existingWallet.getId(), OperationType.DEPOSIT, BigDecimal.ONE);

    BigDecimal expectedAmount = existingWallet.getAmount().add(walletOperationDto.getAmount());

    // WHEN
    mockMvc
        .perform(
            post(walletOperationPath)
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(walletOperationDto)))
        .andDo(print())
        .andExpect(status().isOk())
        .andReturn()
        .getResponse()
        .getContentAsString();

    // THEN
    WalletEntity actualWallet = walletRepository.findById(existingWallet.getId()).get();
    BigDecimal actualAmount = actualWallet.getAmount();
    assertEquals(
        expectedAmount.setScale(5, RoundingMode.HALF_UP),
        actualAmount.setScale(5, RoundingMode.HALF_UP));
  }

  @Test
  @SneakyThrows
  void makeOperationWithdraw() {
    // GIVEN
    saveExistingWallet();
    WalletOperationDto walletOperationDto =
        new WalletOperationDto(existingWallet.getId(), OperationType.WITHDRAW, BigDecimal.ONE);

    BigDecimal expectedAmount = existingWallet.getAmount().subtract(walletOperationDto.getAmount());

    // WHEN
    mockMvc
        .perform(
            post(walletOperationPath)
                .contentType("application/json")
                .content(objectMapper.writeValueAsString(walletOperationDto)))
        .andDo(print())
        .andExpect(status().isOk())
        .andReturn()
        .getResponse()
        .getContentAsString();

    // THEN
    WalletEntity actualWallet = walletRepository.findById(existingWallet.getId()).get();
    BigDecimal actualAmount = actualWallet.getAmount();
    assertEquals(
        expectedAmount.setScale(5, RoundingMode.HALF_UP),
        actualAmount.setScale(5, RoundingMode.HALF_UP));
  }

  @Test
  @SneakyThrows
  void makeOperationFailedIfWalletAmountNotEnough() {
    // GIVEN
    WalletEntity existingWallet = new WalletEntity();
    existingWallet.setAmount(BigDecimal.ZERO);
    walletRepository.save(existingWallet);

    WalletOperationDto walletOperationDto =
        new WalletOperationDto(existingWallet.getId(), OperationType.WITHDRAW, BigDecimal.ONE);

    // WHEN
    String result =
        mockMvc
            .perform(
                post(walletOperationPath)
                    .contentType("application/json")
                    .content(objectMapper.writeValueAsString(walletOperationDto)))
            .andDo(print())
            .andExpect(status().isForbidden())
            .andReturn()
            .getResponse()
            .getContentAsString();

    ErrorResponse errorResponse = objectMapper.readValue(result, ErrorResponse.class);

    // THEN
    assertEquals(
        NotEnoughWalletAmountException.class.getSimpleName(), errorResponse.getExceptionName());
  }

  @Test
  @SneakyThrows
  void makeOperationFailedIfWalletNotFound() {
    // GIVEN
    WalletOperationDto walletOperationDto =
        new WalletOperationDto(UUID.randomUUID(), OperationType.WITHDRAW, BigDecimal.ONE);

    // WHEN
    String result =
        mockMvc
            .perform(
                post(walletOperationPath)
                    .contentType("application/json")
                    .content(objectMapper.writeValueAsString(walletOperationDto)))
            .andDo(print())
            .andExpect(status().isNotFound())
            .andReturn()
            .getResponse()
            .getContentAsString();

    ErrorResponse errorResponse = objectMapper.readValue(result, ErrorResponse.class);

    // THEN
    assertEquals(WalletNotFoundException.class.getSimpleName(), errorResponse.getExceptionName());
  }

  private void saveExistingWallet() {
    existingWallet = new WalletEntity();
    existingWallet.setAmount(BigDecimal.valueOf(12344.45465));
    walletRepository.save(existingWallet);
  }
}

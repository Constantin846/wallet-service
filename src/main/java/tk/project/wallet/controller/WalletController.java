package tk.project.wallet.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tk.project.wallet.dto.WalletCreateDto;
import tk.project.wallet.dto.WalletInfoDto;
import tk.project.wallet.service.WalletService;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${app.controller.endpoints.wallets}")
@Tag(name = "WalletController", description = "API для работы с счетом")
public class WalletController {

  private final WalletService walletService;

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Создание счета")
  public Map<String, UUID> create(@Valid @RequestBody WalletCreateDto wallet) {
    log.info("Получен запрос на создание счета: {}.", wallet);

    UUID walletId = walletService.create(wallet);

    log.info("Выполнен запрос на создание счета: {} c id {}.", wallet, walletId);
    return Map.of("walletId", walletId);
  }

  @GetMapping("/{WALLET_UUID}")
  @Operation(summary = "Получение информации о счете")
  public WalletInfoDto getById(@PathVariable("WALLET_UUID") UUID walletId) {
    log.info("Получен запрос на получение информации о счете с id {}.", walletId);

    WalletInfoDto foundWallet = walletService.getById(walletId);

    log.info("Выполнен запрос на получение информации о счете {}.", foundWallet);
    return foundWallet;
  }
}

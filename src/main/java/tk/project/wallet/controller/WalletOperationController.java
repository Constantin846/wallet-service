package tk.project.wallet.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tk.project.wallet.dto.WalletOperationDto;
import tk.project.wallet.service.WalletOperationService;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${app.controller.endpoints.wallet-operations}")
@Tag(name = "WalletOperationController", description = "API для работы с операциями по счетам")
public class WalletOperationController {

  private final WalletOperationService walletOperationService;

  @PostMapping
  @Operation(summary = "Проведение операции по счету")
  public void makeOperation(@Valid @RequestBody WalletOperationDto walletOperation) {
    log.info("Получен запрос на проведение операции по счету: {}.", walletOperation);

    walletOperationService.makeOperation(walletOperation);

    log.info("Выполнен запрос на проведение операции по счету: {}.", walletOperation);
  }
}

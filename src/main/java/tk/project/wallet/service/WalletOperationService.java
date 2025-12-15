package tk.project.wallet.service;

import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tk.project.wallet.dto.WalletOperationDto;
import tk.project.wallet.entity.WalletEntity;
import tk.project.wallet.enums.OperationType;
import tk.project.wallet.exception.OperationHandlerNotFoundException;
import tk.project.wallet.exception.WalletNotFoundException;
import tk.project.wallet.repository.WalletRepository;
import tk.project.wallet.service.operation.WalletOperationHandler;

@Slf4j
@Service
@RequiredArgsConstructor
public class WalletOperationService {

  private final WalletRepository walletRepository;
  private final Map<OperationType, WalletOperationHandler> walletOperationHandlers;

  @Transactional
  public void makeOperation(WalletOperationDto walletOperationDto) {
    if (!walletOperationHandlers.containsKey(walletOperationDto.getOperationType())) {
      String msg =
          String.format(
              "Не найден обработчик для операции: %s.", walletOperationDto.getOperationType());
      log.warn(msg);
      throw new OperationHandlerNotFoundException(msg);
    }

    WalletEntity existingWallet = getWalletByIdForUpdate(walletOperationDto.getWalletId());

    WalletEntity changedWallet =
        walletOperationHandlers
            .get(walletOperationDto.getOperationType())
            .handleOperation(existingWallet, walletOperationDto.getAmount());

    walletRepository.save(changedWallet);
    log.debug("Операция по счету проведена успешно: {}.", walletOperationDto);
  }

  private WalletEntity getWalletByIdForUpdate(UUID walletId) {
    return walletRepository
        .findByIdForUpdate(walletId)
        .orElseThrow(
            () -> new WalletNotFoundException(String.format("Счет с id %s не найден.", walletId)));
  }
}

package tk.project.wallet.service.operation;

import java.math.BigDecimal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import tk.project.wallet.entity.WalletEntity;
import tk.project.wallet.enums.OperationType;
import tk.project.wallet.exception.NotEnoughWalletAmountException;

@Slf4j
@Component
public class WithdrawOperationHandler implements WalletOperationHandler {

  private static final OperationType OPERATION_TYPE = OperationType.WITHDRAW;

  @Override
  public OperationType getOperationType() {
    return OPERATION_TYPE;
  }

  @Override
  public WalletEntity handleOperation(WalletEntity wallet, BigDecimal operationAmount) {
    BigDecimal walletExistingAmount = wallet.getAmount();

    if (walletExistingAmount.compareTo(operationAmount) < 0) {
      String msg = String.format("Недостаточно средств на счету с id: %s.", wallet.getId());
      log.warn(msg);
      throw new NotEnoughWalletAmountException(msg);
    }

    wallet.setAmount(walletExistingAmount.subtract(operationAmount));
    return wallet;
  }
}

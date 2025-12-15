package tk.project.wallet.service.operation;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;
import tk.project.wallet.entity.WalletEntity;
import tk.project.wallet.enums.OperationType;

@Component
public class DepositOperationHandler implements WalletOperationHandler {

  private static final OperationType OPERATION_TYPE = OperationType.DEPOSIT;

  @Override
  public OperationType getOperationType() {
    return OPERATION_TYPE;
  }

  @Override
  public WalletEntity handleOperation(WalletEntity wallet, BigDecimal operationAmount) {
    wallet.setAmount(wallet.getAmount().add(operationAmount));
    return wallet;
  }
}

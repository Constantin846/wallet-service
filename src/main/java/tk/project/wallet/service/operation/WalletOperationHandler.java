package tk.project.wallet.service.operation;

import java.math.BigDecimal;
import tk.project.wallet.entity.WalletEntity;
import tk.project.wallet.enums.OperationType;

public interface WalletOperationHandler {

  OperationType getOperationType();

  WalletEntity handleOperation(WalletEntity wallet, BigDecimal operationAmount);
}

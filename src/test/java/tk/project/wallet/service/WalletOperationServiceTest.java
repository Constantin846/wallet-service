package tk.project.wallet.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tk.project.wallet.dto.WalletOperationDto;
import tk.project.wallet.enums.OperationType;
import tk.project.wallet.exception.OperationHandlerNotFoundException;
import tk.project.wallet.service.operation.WalletOperationHandler;

@ExtendWith(MockitoExtension.class)
class WalletOperationServiceTest {

  @Mock private Map<OperationType, WalletOperationHandler> walletOperationHandlersMock;
  @InjectMocks private WalletOperationService walletOperationServiceOnTest;

  @Test
  void makeOperationFailedIfOperationHandlerNotFound() {
    // GIVEN
    OperationType operationType = OperationType.DEPOSIT;
    WalletOperationDto walletOperationDto =
        new WalletOperationDto(UUID.randomUUID(), operationType, BigDecimal.ONE);

    when(walletOperationHandlersMock.containsKey(operationType)).thenReturn(false);

    // WHEN // THEN
    assertThrows(
        OperationHandlerNotFoundException.class,
        () -> walletOperationServiceOnTest.makeOperation(walletOperationDto));
  }
}

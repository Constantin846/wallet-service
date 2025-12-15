package tk.project.wallet.enums;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import tk.project.wallet.exception.OperationNotDefinedByStringException;

class OperationTypeTest {

  @Test
  void fromStringFailedIfOperationNotExists() {
    // GIVEN
    String operation = "some operation";

    // WHEN // THEN
    assertThrows(
        OperationNotDefinedByStringException.class, () -> OperationType.fromString(operation));
  }
}

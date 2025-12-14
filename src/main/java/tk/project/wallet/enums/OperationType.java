package tk.project.wallet.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.Arrays;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import tk.project.wallet.exception.OperationNotDefinedByStringException;

@Slf4j
public enum OperationType {
  DEPOSIT,
  WITHDRAW;

  @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
  public static OperationType fromString(String string) {
    try {
      return OperationType.valueOf(string);

    } catch (Exception ex) {
      String operations =
          Arrays.stream(OperationType.values()).map(Enum::name).collect(Collectors.joining(", "));

      String message =
          String.format("Операция %s не определена; используйте: %s.", string, operations);
      log.warn(message);
      throw new OperationNotDefinedByStringException(message);
    }
  }
}

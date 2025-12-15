package tk.project.wallet.exception;

public class OperationHandlerNotFoundException extends RuntimeException {

  public OperationHandlerNotFoundException(String message) {
    super(message);
  }
}

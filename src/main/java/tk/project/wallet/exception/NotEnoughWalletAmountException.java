package tk.project.wallet.exception;

public class NotEnoughWalletAmountException extends RuntimeException {

  public NotEnoughWalletAmountException(String message) {
    super(message);
  }
}

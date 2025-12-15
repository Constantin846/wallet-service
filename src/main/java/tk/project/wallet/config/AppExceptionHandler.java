package tk.project.wallet.config;

import java.time.Instant;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import tk.project.wallet.dto.ErrorResponse;
import tk.project.wallet.exception.NotEnoughWalletAmountException;
import tk.project.wallet.exception.OperationHandlerNotFoundException;
import tk.project.wallet.exception.WalletNotFoundException;

@Slf4j
@RestControllerAdvice
public class AppExceptionHandler {

  @ResponseStatus(HttpStatus.NOT_FOUND)
  @ExceptionHandler(
      exception = {OperationHandlerNotFoundException.class, WalletNotFoundException.class})
  public ErrorResponse handleNotFound(RuntimeException ex) {
    return buildErrorResponse(ex, HttpStatus.NOT_FOUND);
  }

  @ResponseStatus(HttpStatus.FORBIDDEN)
  @ExceptionHandler(NotEnoughWalletAmountException.class)
  public ErrorResponse handleForbidden(RuntimeException ex) {
    return buildErrorResponse(ex, HttpStatus.FORBIDDEN);
  }

  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ErrorResponse handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {
    Throwable causeEx = ex.getCause().getCause();
    return buildErrorResponse(causeEx, HttpStatus.BAD_REQUEST, causeEx.getMessage());
  }

  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ErrorResponse handlerValidException(MethodArgumentNotValidException ex) {
    String message =
        ex.getFieldErrors().stream()
            .map(
                fieldError ->
                    String.format("%s: %s", fieldError.getField(), fieldError.getDefaultMessage()))
            .collect(Collectors.joining("; "));
    return buildErrorResponse(ex, HttpStatus.BAD_REQUEST, message);
  }

  @ExceptionHandler(Throwable.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ErrorResponse uncaughtExceptionHandler(Throwable ex) {
    return buildErrorResponse(
        ex, HttpStatus.INTERNAL_SERVER_ERROR, HttpStatus.INTERNAL_SERVER_ERROR.name());
  }

  private ErrorResponse buildErrorResponse(Throwable ex, HttpStatus status) {
    return buildErrorResponse(ex, status, ex.getMessage());
  }

  private ErrorResponse buildErrorResponse(Throwable ex, HttpStatus status, String message) {
    log.warn("Ошибка [{}]: {}", status.value(), message, ex);
    return new ErrorResponse(
        ex.getClass().getSimpleName(), message, Instant.now(), ex.getStackTrace()[0].getFileName());
  }
}

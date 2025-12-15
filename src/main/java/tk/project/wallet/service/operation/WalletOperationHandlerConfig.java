package tk.project.wallet.service.operation;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tk.project.wallet.enums.OperationType;

@Configuration
public class WalletOperationHandlerConfig {

  @Bean
  public Map<OperationType, WalletOperationHandler> walletOperationHandlers(
      List<WalletOperationHandler> walletOperationHandlers) {

    return walletOperationHandlers.stream()
        .collect(Collectors.toMap(WalletOperationHandler::getOperationType, Function.identity()));
  }
}

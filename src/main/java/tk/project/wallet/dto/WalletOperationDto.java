package tk.project.wallet.dto;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import tk.project.wallet.enums.OperationType;

@Getter
@Builder
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@Schema(description = "DTO для проведения операции по счету")
public class WalletOperationDto {

  @NotNull
  @Schema(description = "Id счета", requiredMode = REQUIRED)
  private final UUID walletId;

  @NotNull
  @Schema(description = "Тип операции", requiredMode = REQUIRED)
  private final OperationType operationType;

  @NotNull
  @Positive
  @Schema(description = "Сумма операции", requiredMode = REQUIRED)
  private final BigDecimal amount;
}

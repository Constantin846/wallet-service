package tk.project.wallet.dto;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
@EqualsAndHashCode
@AllArgsConstructor
@Schema(description = "DTO для создания счета")
public class WalletCreateDto {

  @NotNull
  @PositiveOrZero
  @Schema(description = "Сумма на счете", requiredMode = REQUIRED)
  private final BigDecimal amount;
}

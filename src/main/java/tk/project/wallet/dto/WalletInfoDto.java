package tk.project.wallet.dto;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.UUID;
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
@Schema(description = "DTO для информации о счете")
public class WalletInfoDto {

  @Schema(description = "Id счета", requiredMode = REQUIRED)
  private final UUID id;

  @Schema(description = "Сумма на счете", requiredMode = REQUIRED)
  private final BigDecimal amount;
}

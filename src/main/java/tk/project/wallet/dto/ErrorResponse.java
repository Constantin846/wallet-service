package tk.project.wallet.dto;

import static io.swagger.v3.oas.annotations.media.Schema.RequiredMode.REQUIRED;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;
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
@Schema(description = "DTO для информации об ошибке")
public class ErrorResponse {

  @Schema(description = "Имя ошибки", requiredMode = REQUIRED)
  private final String exceptionName;

  @Schema(description = "Сообщение ошибки", requiredMode = REQUIRED)
  private final String errorMessage;

  @Schema(description = "Время ошибки", requiredMode = REQUIRED)
  private final Instant timestamp;

  @Schema(description = "Имя класса, в котором произошла ошибка", requiredMode = REQUIRED)
  private final String className;
}

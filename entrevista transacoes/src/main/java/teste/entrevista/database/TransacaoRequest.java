
package teste.entrevista.database;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransacaoRequest {

    @NotNull(message = "O valor é obrigatório")
    @Positive(message = "O valor precisa ser positivo")
    private BigDecimal valor;

    @NotNull(message = "A data é obrigatória")
    @PastOrPresent(message = "A data da transação não pode ser futura")
    private OffsetDateTime data;
}

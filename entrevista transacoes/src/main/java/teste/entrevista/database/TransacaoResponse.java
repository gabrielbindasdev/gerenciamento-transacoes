package teste.entrevista.database;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransacaoResponse {

    private Integer id;
    private BigDecimal valor;
    private OffsetDateTime data;
}

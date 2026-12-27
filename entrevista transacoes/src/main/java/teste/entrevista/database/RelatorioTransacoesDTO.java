package teste.entrevista.database;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class RelatorioTransacoesDTO {

    private long quantidade;
    private BigDecimal maiorValor;
    private BigDecimal menorValor;
    private BigDecimal media;
}
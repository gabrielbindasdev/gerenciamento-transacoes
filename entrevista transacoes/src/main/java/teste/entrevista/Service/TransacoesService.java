package teste.entrevista.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import teste.entrevista.Entity.TransacaoEntity;
import teste.entrevista.Gerenciadordeerros.IdNaoCadastrado;
import teste.entrevista.Repository.ItransacoesRepository;
import teste.entrevista.database.RelatorioTransacoesDTO;
import teste.entrevista.database.TransacaoRequest;
import teste.entrevista.database.TransacaoResponse;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransacoesService {

    private final ItransacoesRepository itransacoesRepository;

    @Transactional(readOnly = true)
    public List<TransacaoResponse> findAll() {
        return itransacoesRepository.findAll()
                .stream()
                .map(transacao -> TransacaoResponse.builder()
                        .id(transacao.getId())
                        .valor(transacao.getValor())
                        .data(transacao.getDatahora())
                        .build())
                .toList();
    }

    @Transactional
    public void cadastrarTransacao(TransacaoRequest transacaoRequest) {
        TransacaoEntity transacao = TransacaoEntity.builder()
                .valor(transacaoRequest.getValor())
                .datahora(OffsetDateTime.now())
                .build();

        TransacaoEntity save = itransacoesRepository.save(transacao);

    }

    @Transactional
    public void deletar(Integer id) {
        if (!itransacoesRepository.existsById(id)) {
            throw new IdNaoCadastrado("ESSE ID NAO EXISTE");
        }
        itransacoesRepository.deleteById(id);
    }


    public RelatorioTransacoesDTO relatorioUltimoMinuto() {

        OffsetDateTime uminuto = OffsetDateTime.now().minusMinutes(1);

        List<TransacaoEntity> transacao = itransacoesRepository.findByDatahoraAfter(uminuto);

        if (transacao.isEmpty()) {
            throw new IdNaoCadastrado("nenhuma transacao aconteceu no ultimo minuto");
        }

       long quantidade = transacao.size();

        BigDecimal maior = transacao.stream().map(TransacaoEntity::getValor).max(BigDecimal::compareTo).get();

        BigDecimal menor = transacao.stream().map(TransacaoEntity::getValor).min(BigDecimal::compareTo).get();

        BigDecimal soma = transacao.stream().map(TransacaoEntity::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal media = soma.divide(BigDecimal.valueOf(quantidade), RoundingMode.HALF_DOWN);

        return RelatorioTransacoesDTO.builder()
                .quantidade(quantidade)
                .maiorValor(maior)
                .menorValor(menor)
                .media(media)
                .build();


    }
}


package teste.entrevista.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import teste.entrevista.Entity.TransacaoEntity;

import java.time.OffsetDateTime;
import java.util.List;

public interface ItransacoesRepository extends JpaRepository <TransacaoEntity, Integer> {

    List<TransacaoEntity> findByDatahoraAfter(OffsetDateTime data);

}

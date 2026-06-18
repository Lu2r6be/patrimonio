package br.com.fiap.patrimonio.domain.unidade;

import br.com.fiap.patrimonio.enums.TipoUnidade;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UnidadeRepository extends JpaRepository<Unidade, Long> {
    List<Unidade> findByTipo(TipoUnidade tipo);
}
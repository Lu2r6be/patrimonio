package br.com.fiap.patrimonio.domain.objeto;

import br.com.fiap.patrimonio.enums.StatusObjeto;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ObjetoRepository extends JpaRepository<Objeto, Long> {
    List<Objeto> findByStatus(StatusObjeto status);
}

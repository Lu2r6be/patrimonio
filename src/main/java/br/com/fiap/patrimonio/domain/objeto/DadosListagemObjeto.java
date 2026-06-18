package br.com.fiap.patrimonio.domain.objeto;

import br.com.fiap.patrimonio.enums.EstadoConservacao;
import br.com.fiap.patrimonio.enums.StatusObjeto;
import br.com.fiap.patrimonio.enums.TipoObjeto;

public record DadosListagemObjeto(
    Long id,
    String nome,
    TipoObjeto tipo,
    StatusObjeto status,
    EstadoConservacao conservacao,
    String unidadeNome
) {
    public DadosListagemObjeto(Objeto o) {
        this(o.getId(), o.getNome(), o.getTipo(), o.getStatus(),
             o.getConservacao(), o.getUnidade().getNome());
    }
}

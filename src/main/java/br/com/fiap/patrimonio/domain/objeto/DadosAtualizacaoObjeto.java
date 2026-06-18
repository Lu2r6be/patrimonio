package br.com.fiap.patrimonio.domain.objeto;

import br.com.fiap.patrimonio.enums.EstadoConservacao;
import br.com.fiap.patrimonio.enums.StatusObjeto;
import br.com.fiap.patrimonio.enums.TipoObjeto;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoObjeto(
    @NotNull Long id,
    String nome,
    TipoObjeto tipo,
    StatusObjeto status,
    EstadoConservacao conservacao,
    Long unidadeId
) {}

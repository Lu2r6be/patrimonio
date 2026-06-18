package br.com.fiap.patrimonio.domain.objeto;

import br.com.fiap.patrimonio.enums.EstadoConservacao;
import br.com.fiap.patrimonio.enums.StatusObjeto;
import br.com.fiap.patrimonio.enums.TipoObjeto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DadosCadastroObjeto(
    @NotBlank String nome,
    String descricao,
    @NotNull TipoObjeto tipo,
    @NotNull StatusObjeto status,
    @NotNull EstadoConservacao conservacao,
    @NotNull Long unidadeId
) {}

package br.com.fiap.patrimonio.domain.unidade;

import br.com.fiap.patrimonio.enums.TipoUnidade;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoUnidade(
    @NotNull Long id,
    String nome,
    TipoUnidade tipo,
    String logradouro,
    String numero,
    String complemento,
    String bairro,
    String cidade,
    String estado,
    String cep
) {}
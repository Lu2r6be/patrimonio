package br.com.fiap.patrimonio.domain.unidade;

import br.com.fiap.patrimonio.enums.TipoUnidade;
import jakarta.validation.constraints.*;

public record DadosCadastroUnidade(
    @NotBlank String nome,
    @NotNull TipoUnidade tipo,
    @NotBlank String logradouro,
    @NotBlank String numero,
    String complemento,
    @NotBlank String bairro,
    @NotBlank String cidade,
    @NotBlank @Size(min=2, max=2) String estado,
    @NotBlank String cep
) {}
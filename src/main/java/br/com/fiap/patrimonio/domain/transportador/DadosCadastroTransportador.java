package br.com.fiap.patrimonio.domain.transportador;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DadosCadastroTransportador(
    @NotBlank String modelo,
    @NotBlank String placa,
    @NotNull @Positive Double capacidadeKg,
    Long unidadeBaseId
) {}

package br.com.fiap.patrimonio.domain.transportador;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record DadosAtualizacaoTransportador(
    @NotNull Long id,
    String modelo,
    String placa,
    @Positive Double capacidadeKg,
    Long unidadeBaseId
) {}

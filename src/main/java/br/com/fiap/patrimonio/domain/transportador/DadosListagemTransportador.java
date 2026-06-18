package br.com.fiap.patrimonio.domain.transportador;

public record DadosListagemTransportador(
    Long id,
    String modelo,
    String placa,
    Double capacidadeKg,
    String unidadeBaseNome
) {
    public DadosListagemTransportador(Transportador t) {
        this(
            t.getId(),
            t.getModelo(),
            t.getPlaca(),
            t.getCapacidadeKg(),
            t.getUnidadeBase() != null ? t.getUnidadeBase().getNome() : null
        );
    }
}

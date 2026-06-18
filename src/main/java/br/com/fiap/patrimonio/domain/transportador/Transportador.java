package br.com.fiap.patrimonio.domain.transportador;

import br.com.fiap.patrimonio.domain.unidade.Unidade;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_transportadores")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Transportador {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String modelo;

    @Column(unique = true)
    private String placa;

    private Double capacidadeKg;

    @ManyToOne
    @JoinColumn(name = "unidade_base_id")
    private Unidade unidadeBase;

    public Transportador(DadosCadastroTransportador dados, Unidade unidadeBase) {
        this.modelo = dados.modelo();
        this.placa = dados.placa().toUpperCase();
        this.capacidadeKg = dados.capacidadeKg();
        this.unidadeBase = unidadeBase;
    }

    public void atualizar(DadosAtualizacaoTransportador dados, Unidade novaUnidade) {
        if (dados.modelo() != null) this.modelo = dados.modelo();
        if (dados.placa() != null) this.placa = dados.placa().toUpperCase();
        if (dados.capacidadeKg() != null) this.capacidadeKg = dados.capacidadeKg();
        if (novaUnidade != null) this.unidadeBase = novaUnidade;
    }
}

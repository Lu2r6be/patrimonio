package br.com.fiap.patrimonio.domain.objeto;

import br.com.fiap.patrimonio.domain.unidade.Unidade;
import br.com.fiap.patrimonio.enums.EstadoConservacao;
import br.com.fiap.patrimonio.enums.StatusObjeto;
import br.com.fiap.patrimonio.enums.TipoObjeto;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_objetos")
@Getter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class Objeto {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;

    @Enumerated(EnumType.STRING)
    private TipoObjeto tipo;

    @Enumerated(EnumType.STRING)
    private StatusObjeto status;

    @Enumerated(EnumType.STRING)
    private EstadoConservacao conservacao;

    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    public Objeto(DadosCadastroObjeto dados, Unidade unidade) {
        this.nome = dados.nome();
        this.descricao = dados.descricao();
        this.tipo = dados.tipo();
        this.status = dados.status();
        this.conservacao = dados.conservacao();
        this.unidade = unidade;
    }

    public void atualizar(DadosAtualizacaoObjeto dados, Unidade novaUnidade) {
        if (dados.nome() != null) this.nome = dados.nome();
        if (dados.tipo() != null) this.tipo = dados.tipo();
        if (dados.status() != null) this.status = dados.status();
        if (dados.conservacao() != null) this.conservacao = dados.conservacao();
        if (novaUnidade != null) this.unidade = novaUnidade;
    }

    public boolean isAtivo() {
        return this.status == StatusObjeto.ATIVO;
    }
}

package br.com.fiap.patrimonio.domain.unidade;

import br.com.fiap.patrimonio.enums.TipoUnidade;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_unidades")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Unidade {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoUnidade tipo;

    private String logradouro;
    private String numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    public Unidade(DadosCadastroUnidade dados) {
        this.nome = dados.nome();
        this.tipo = dados.tipo();
        this.logradouro = dados.logradouro();
        this.numero = dados.numero();
        this.complemento = dados.complemento();
        this.bairro = dados.bairro();
        this.cidade = dados.cidade();
        this.estado = dados.estado();
        this.cep = dados.cep();
    }

    public void atualizar(DadosAtualizacaoUnidade dados) {
        if (dados.nome() != null)        this.nome = dados.nome();
        if (dados.tipo() != null)        this.tipo = dados.tipo();
        if (dados.logradouro() != null)  this.logradouro = dados.logradouro();
        if (dados.numero() != null)      this.numero = dados.numero();
        if (dados.complemento() != null) this.complemento = dados.complemento();
        if (dados.bairro() != null)      this.bairro = dados.bairro();
        if (dados.cidade() != null)      this.cidade = dados.cidade();
        if (dados.estado() != null)      this.estado = dados.estado();
        if (dados.cep() != null)         this.cep = dados.cep();
    }
}
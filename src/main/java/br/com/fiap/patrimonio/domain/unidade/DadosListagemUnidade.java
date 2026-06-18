package br.com.fiap.patrimonio.domain.unidade;

import br.com.fiap.patrimonio.enums.TipoUnidade;

public record DadosListagemUnidade(Long id, String nome, TipoUnidade tipo, String cidade) {
    public DadosListagemUnidade(Unidade u) {
        this(u.getId(), u.getNome(), u.getTipo(), u.getCidade());
    }
}
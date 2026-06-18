package br.com.fiap.patrimonio.controller;

import br.com.fiap.patrimonio.domain.unidade.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/unidades")
public class UnidadeController {

    @Autowired
    private UnidadeRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosListagemUnidade> cadastrar(
            @RequestBody @Valid DadosCadastroUnidade dados,
            UriComponentsBuilder uriBuilder) {
        var unidade = new Unidade(dados);
        repository.save(unidade);
        var uri = uriBuilder.path("/unidades/{id}").buildAndExpand(unidade.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosListagemUnidade(unidade));
    }

    @GetMapping
    public ResponseEntity<List<DadosListagemUnidade>> listar() {
        var lista = repository.findAll().stream()
                .map(DadosListagemUnidade::new).toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosListagemUnidade> detalhar(@PathVariable Long id) {
        var unidade = repository.getReferenceById(id);
        return ResponseEntity.ok(new DadosListagemUnidade(unidade));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DadosListagemUnidade> atualizar(
            @RequestBody @Valid DadosAtualizacaoUnidade dados) {
        var unidade = repository.getReferenceById(dados.id());
        unidade.atualizar(dados);
        return ResponseEntity.ok(new DadosListagemUnidade(unidade));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
package br.com.fiap.patrimonio.controller;

import br.com.fiap.patrimonio.domain.transportador.*;
import br.com.fiap.patrimonio.domain.unidade.Unidade;
import br.com.fiap.patrimonio.domain.unidade.UnidadeRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/transportadores")
public class TransportadorController {

    @Autowired
    private TransportadorRepository transportadorRepository;

    @Autowired
    private UnidadeRepository unidadeRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosListagemTransportador> cadastrar(
            @RequestBody @Valid DadosCadastroTransportador dados,
            UriComponentsBuilder uriBuilder) {
        Unidade unidadeBase = dados.unidadeBaseId() != null
                ? unidadeRepository.getReferenceById(dados.unidadeBaseId())
                : null;
        var transportador = new Transportador(dados, unidadeBase);
        transportadorRepository.save(transportador);
        var uri = uriBuilder.path("/transportadores/{id}").buildAndExpand(transportador.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosListagemTransportador(transportador));
    }

    @GetMapping
    public ResponseEntity<List<DadosListagemTransportador>> listar() {
        var lista = transportadorRepository.findAll().stream()
                .map(DadosListagemTransportador::new).toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosListagemTransportador> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(new DadosListagemTransportador(transportadorRepository.getReferenceById(id)));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DadosListagemTransportador> atualizar(
            @RequestBody @Valid DadosAtualizacaoTransportador dados) {
        var transportador = transportadorRepository.getReferenceById(dados.id());
        Unidade novaUnidade = dados.unidadeBaseId() != null
                ? unidadeRepository.getReferenceById(dados.unidadeBaseId())
                : null;
        transportador.atualizar(dados, novaUnidade);
        return ResponseEntity.ok(new DadosListagemTransportador(transportador));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        transportadorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

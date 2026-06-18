package br.com.fiap.patrimonio.controller;

import br.com.fiap.patrimonio.domain.objeto.*;
import br.com.fiap.patrimonio.domain.unidade.Unidade;
import br.com.fiap.patrimonio.domain.unidade.UnidadeRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/objetos")
public class ObjetoController {

    @Autowired
    private ObjetoRepository objetoRepository;

    @Autowired
    private UnidadeRepository unidadeRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DadosListagemObjeto> cadastrar(
            @RequestBody @Valid DadosCadastroObjeto dados,
            UriComponentsBuilder uriBuilder) {
        var unidade = unidadeRepository.getReferenceById(dados.unidadeId());
        var objeto = new Objeto(dados, unidade);
        objetoRepository.save(objeto);
        var uri = uriBuilder.path("/objetos/{id}").buildAndExpand(objeto.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosListagemObjeto(objeto));
    }

    @GetMapping
    public ResponseEntity<List<DadosListagemObjeto>> listar() {
        var lista = objetoRepository.findAll().stream()
                .map(DadosListagemObjeto::new).toList();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosListagemObjeto> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(new DadosListagemObjeto(objetoRepository.getReferenceById(id)));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DadosListagemObjeto> atualizar(
            @RequestBody @Valid DadosAtualizacaoObjeto dados) {
        var objeto = objetoRepository.getReferenceById(dados.id());
        Unidade novaUnidade = dados.unidadeId() != null
                ? unidadeRepository.getReferenceById(dados.unidadeId())
                : null;
        objeto.atualizar(dados, novaUnidade);
        return ResponseEntity.ok(new DadosListagemObjeto(objeto));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        var objeto = objetoRepository.getReferenceById(id);
        if (objeto.isAtivo()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        objetoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

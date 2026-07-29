package com.generation.lojagames.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.generation.lojagames.model.Produto;
import com.generation.lojagames.repository.ProdutoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/produto")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    /**
     * Lista todos os produtos
     */
    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        return ResponseEntity.ok(produtoRepository.findAll());
    }

    /**
     * Cria um novo produto
     */
    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(produtoRepository.save(produto));
    }

    /**
     * Cria múltiplos produtos
     */
    @PostMapping("/lista")
    public ResponseEntity<List<Produto>> cadastrarLista(@Valid @RequestBody List<Produto> produtos) {
        if (produtos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(produtoRepository.saveAll(produtos));
    }

    /**
     * Busca um produto por ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return produtoRepository.findById(id)
                .map(resposta -> ResponseEntity.ok(resposta))
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * Lista produtos ordenados pelo menor preço
     */
    @GetMapping("/menor-preco")
    public ResponseEntity<List<Produto>> listarPorMenorPreco() {
        return ResponseEntity.ok(produtoRepository.findAllByOrderByPrecoAsc());
    }

    /**
     * Lista produtos ordenados pelo maior preço
     */
    @GetMapping("/maior-preco")
    public ResponseEntity<List<Produto>> listarPorMaiorPreco() {
        return ResponseEntity.ok(produtoRepository.findAllByOrderByPrecoDesc());
    }

    /**
     * Atualiza um produto existente
     */
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @Valid @RequestBody Produto produto) {
        if (!produtoRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        produto.setId(id);
        return ResponseEntity.ok(produtoRepository.save(produto));
    }

    /**
     * Remove um produto por ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!produtoRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        produtoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Remove todos os produtos (cuidado em produção!)
     */
    @DeleteMapping
    public ResponseEntity<Void> deletarTodos() {
        produtoRepository.deleteAll();
        return ResponseEntity.noContent().build();
    }
}
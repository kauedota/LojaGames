package com.generation.lojagames.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.generation.lojagames.model.Produto;
import com.generation.lojagames.repository.ProdutoRepository;

@RestController
@RequestMapping("/produto")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    // READ - listar todos
    @GetMapping
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    // CREATE - adicionar novo
    @PostMapping
    public Produto criar(@RequestBody Produto produto) {
        return produtoRepository.save(produto);
    }
    
    // CREATE - adicionar lista de produtos
    @PostMapping("/lista")
    public List<Produto> cadastrarLista(@RequestBody List<Produto> produtos) {
        return produtoRepository.saveAll(produtos);
    }


    // READ - buscar por ID
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        return produtoRepository.findById(id).orElse(null);
    }
    
    @GetMapping("/menor-preco")
    public List<Produto> listarPorMenorPreco() {
        // Chama o método do repository que ordena pelo menor preço
        return produtoRepository.findAllByOrderByPrecoAsc();
    }

    @GetMapping("/maior-preco")
    public List<Produto> listarPorMaiorPreco() {
        // Chama o método do repository que ordena pelo maior preço
        return produtoRepository.findAllByOrderByPrecoDesc();
    }

    // UPDATE - atualizar existente
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {
        produto.setId(id);
        return produtoRepository.save(produto);
    }

    // DELETE - remover por ID
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        produtoRepository.deleteById(id);
    }

    // DELETE ALL - remover todos
    @DeleteMapping
    public void deletarTodos() {
        produtoRepository.deleteAll();
    }

}

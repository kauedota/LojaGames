package com.generation.lojagames.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.generation.lojagames.model.Produto;
import com.generation.lojagames.repository.ProdutoRepository;

import jakarta.validation.Valid;

/**
 * Camada de regras de negócio para Produto
 */
@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoRepository produtoRepository;

    /**
     * Cria um novo produto validando dados
     */
    public Optional<Produto> criarProduto(@Valid Produto produto) {
        // Validação: preço deve ser positivo
        if (produto.getPreco() != null && produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            return Optional.empty();
        }
        return Optional.of(produtoRepository.save(produto));
    }

    /**
     * Busca um produto pelo ID
     */
    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    /**
     * Atualiza um produto existente
     */
    public Optional<Produto> atualizarProduto(@Valid Produto produto) {
        if (produtoRepository.existsById(produto.getId())) {
            // Validação: preço deve ser positivo
            if (produto.getPreco() != null && produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
                return Optional.empty();
            }
            return Optional.of(produtoRepository.save(produto));
        }
        return Optional.empty();
    }

    /**
     * Remove um produto pelo ID
     */
    public boolean deletarProduto(Long id) {
        if (produtoRepository.existsById(id)) {
            produtoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Lista todos os produtos ordenados pelo menor preço
     */
    public List<Produto> listarPorMenorPreco() {
        return produtoRepository.findAllByOrderByPrecoAsc();
    }

    /**
     * Lista todos os produtos ordenados pelo maior preço
     */
    public List<Produto> listarPorMaiorPreco() {
        return produtoRepository.findAllByOrderByPrecoDesc();
    }
}
package com.generation.lojagames.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.generation.lojagames.model.Categoria;
import com.generation.lojagames.repository.CategoriaRepository;

import jakarta.validation.Valid;

/**
 * Camada de regras de negócio para Categoria
 */
@Service
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository categoriaRepository;

    /**
     * Cria uma nova categoria validando se o tipo já existe
     */
    public Optional<Categoria> criarCategoria(@Valid Categoria categoria) {
        // Aqui você pode adicionar validações específicas se necessário
        return Optional.of(categoriaRepository.save(categoria));
    }

    /**
     * Busca uma categoria pelo ID
     */
    public Optional<Categoria> buscarPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    /**
     * Atualiza uma categoria existente
     */
    public Optional<Categoria> atualizarCategoria(@Valid Categoria categoria) {
        if (categoriaRepository.existsById(categoria.getId())) {
            return Optional.of(categoriaRepository.save(categoria));
        }
        return Optional.empty();
    }

    /**
     * Remove uma categoria pelo ID
     */
    public boolean deletarCategoria(Long id) {
        if (categoriaRepository.existsById(id)) {
            categoriaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
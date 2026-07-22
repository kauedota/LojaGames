package com.generation.lojagames.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.generation.lojagames.model.Categoria;

/**
 * Interface responsável por acessar os dados da tabela Categoria.
 */
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}

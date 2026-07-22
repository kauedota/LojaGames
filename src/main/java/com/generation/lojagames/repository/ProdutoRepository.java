package com.generation.lojagames.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.generation.lojagames.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    // Retorna todos os produtos ordenados pelo preço em ordem crescente (menor primeiro)
    List<Produto> findAllByOrderByPrecoAsc();

    // Retorna todos os produtos ordenados pelo preço em ordem decrescente (maior primeiro)
    List<Produto> findAllByOrderByPrecoDesc();
}

package com.generation.lojagames.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // chave primária auto-incrementada
    private Long id;

    private String nome;
    private double preco;

    @ManyToOne // Muitos produtos podem pertencer a uma categoria
    @JoinColumn(name = "categoria_id") // Define a coluna de junção para a relação ManyToOne
    @JsonBackReference // Evita referência circular durante a serialização JSON
    private Categoria categoria;


    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}

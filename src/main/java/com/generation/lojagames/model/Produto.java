package com.generation.lojagames.model;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // chave primária auto-incrementada
    private Long id;
    
    @NotBlank
    @Size(min = 3, max = 255, message = "O nome deve ter no mínimo 3 caracteres e no maximo 255 caracteres")
    private String nome;
    
    @NotNull
    @Positive(message = "O preço deve ser positivo")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal preco;
    
    @Size(max = 500, message = "O link da foto deve ter no máximo 500 caracteres")
	private String foto;
    
    @ManyToOne // Muitos produtos podem pertencer a uma categoria
    @JoinColumn(name = "categoria_id") // Define a coluna de junção para a relação ManyToOne
    @JsonBackReference // Evita referência circular durante a serialização JSON
    private Categoria categoria;

    // Getters e Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}
    
    
}

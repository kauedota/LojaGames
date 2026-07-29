package com.generation.lojagames.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity // Indica a entidade do banco de dados
@Table(name = "tb_usuarios") // Indica o nome da tabela no banco de dados
public class Usuario {
	
	@Id // Indica a chave primária da tabela
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Indica que o valor da chave primária será gerado automaticamente
	private Long id; // Atributo id do tipo Long
	
	@NotBlank(message = "O nome é obrigatório") // Validação para não permitir valor nulo ou vazio
	@Size(max = 255, message = "O nome deve conter no máximo 255 caracteres") // Validação para verificar se o valor tem no máximo 255 caracteres
	private String nome;
	
	@NotBlank(message = "O usuário é obrigatório")
	@Size(max = 255, message = "O nome deve conter no máximo 255 caracteres") // Validação para verificar se o valor tem no máximo 255 caracteres
	@Email(message = "O email deve ser válido") // Validação para verificar se o valor é um email válido
	private String usuario;
	
	@NotBlank(message = "A senha é obrigatória") // Validação para não permitir valor nulo ou vazio
	@Size(min = 8, max = 255, message = "A senha deve ter no mínimo 8 caracteres") // Validação para verificar se o valor tem no mínimo 8 caracteres
	private String senha;
	
	@Size(max = 500, message = "O link da foto deve ter no máximo 500 caracteres")
	private String foto;
	
	@NotNull(message = "Atributo data de nascimento do cliente é obrigatório!")
    @Past(message = "A data de nascimento deve ser anterior à data atual!")
    @Column(name = "data_nascimento", nullable = false)
    private LocalDate dataNascimento;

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

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getFoto() {
		return foto;
	}

	public void setFoto(String foto) {
		this.foto = foto;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
	
	
	
}
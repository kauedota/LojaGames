package com.generation.lojagames.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.generation.lojagames.model.Usuario;
import com.generation.lojagames.model.UsuarioLogin;
import com.generation.lojagames.repository.UsuarioRepository;
import com.generation.lojagames.security.JwtService;

import jakarta.validation.Valid;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    /**
     * Autentica o usuário comparando a senha com BCrypt e gerando um token JWT
     */
    public Optional<UsuarioLogin> autenticarUsuario(@Valid UsuarioLogin usuarioLogin) {
        Optional<Usuario> usuarioBanco = usuarioRepository.findByUsuario(usuarioLogin.getUsuario());

        if (usuarioBanco.isPresent()) {
            Usuario usuario = usuarioBanco.get();
            
            // Verifica a senha com BCrypt
            if (passwordEncoder.matches(usuarioLogin.getSenha(), usuario.getSenha())) {
                // Gera o token JWT
                String token = jwtService.gerarToken(usuario.getUsuario());
                
                // Popula o UsuarioLogin com os dados
                UsuarioLogin resposta = new UsuarioLogin();
                resposta.setId(usuario.getId());
                resposta.setNome(usuario.getNome());
                resposta.setUsuario(usuario.getUsuario());
                resposta.setFoto(usuario.getFoto());
                resposta.setDataNascimento(usuario.getDataNascimento());
                resposta.setToken(token);
                
                return Optional.of(resposta);
            }
        }
        return Optional.empty();
    }

    /**
     * Busca um usuário pelo ID
     */
    public Optional<Usuario> getById(Long id) {
        return usuarioRepository.findById(id);
    }

    /**
     * Atualiza um usuário existente
     * Valida se o usuário existe antes de atualizar
     */
    public Optional<Usuario> atualizarUsuario(@Valid Usuario usuario) {
        if (usuarioRepository.existsById(usuario.getId())) {
            // Criptografa a senha antes de salvar
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return Optional.of(usuarioRepository.save(usuario));
        }
        return Optional.empty();
    }

    /**
     * Cadastra um novo usuário
     * Criptografa a senha antes de salvar
     */
    public Optional<Usuario> cadastrarUsuario(@Valid Usuario usuario) {
        // Verifica se o email já existe
        if (usuarioRepository.findByUsuario(usuario.getUsuario()).isEmpty()) {
            // Criptografa a senha
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return Optional.of(usuarioRepository.save(usuario));
        }
        return Optional.empty();
    }

}
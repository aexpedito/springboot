package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository; // Injeção de Dependência (Baixo Acoplamento)

    public Usuario criarUsuario(Usuario usuario) {
        // O banco gera o ID automaticamente, não precisamos mais do contadorId++
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll(); // SQL: SELECT * FROM tb_usuario
    }

    public Usuario buscarPorId(Long id) {
        // O JPA retorna um Optional (evita NullPointerException)
        return usuarioRepository.findById(id).orElse(null);
    }

    public void deletarUsuario(Long id) {
        usuarioRepository.deleteById(id); // SQL: DELETE FROM tb_usuario WHERE id = ?
    }
}

package com.example.demo;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest // Configura o Spring para testar apenas a camada de persistência

public class UserJPATests {

        @Autowired
        private UsuarioRepository repository;

        @Test
        void devePersistirUsuarioNoBanco() {
            Usuario user = new Usuario("Gemini", "gemini@ai.com");

            // Ação
            Usuario salvo = repository.save(user);

            // Verificação (Asserts do JUnit)
            assertNotNull(salvo.getId()); // Se o ID não for nulo, o banco criou a linha!
            assertEquals("Gemini", salvo.getNome());
        }
}

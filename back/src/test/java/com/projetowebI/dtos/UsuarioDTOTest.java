package com.projetowebI.dtos;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.projetowebI.models.Usuario;
import org.junit.jupiter.api.Test;

class UsuarioDTOTest {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void naoSerializaHashDaSenha() throws Exception {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(1);
        usuario.setNomeUsuario("Romário");
        usuario.setEmail("romario@example.com");
        usuario.setSenha("hash-bcrypt");

        String json = objectMapper.writeValueAsString(new UsuarioDTO(usuario));

        assertThat(json).contains("romario@example.com");
        assertThat(json).doesNotContain("senha", "hash-bcrypt");
    }
}

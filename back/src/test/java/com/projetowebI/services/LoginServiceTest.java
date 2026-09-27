package com.projetowebI.services;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.projetowebI.models.Usuario;
import com.projetowebI.repositories.UsuarioRepository;
import com.projetowebI.services.impl.LoginService;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class LoginServiceTest {
    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    private LoginService loginService;

    @BeforeEach
    void setUp() {
        loginService = new LoginService(usuarioRepository, passwordEncoder);
    }

    @Test
    void autenticaQuandoSenhaConfere() {
        Usuario usuario = new Usuario();
        usuario.setEmail("romario@example.com");
        usuario.setSenha("hash-bcrypt");
        when(usuarioRepository.findByEmail("romario@example.com")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("senha-correta", "hash-bcrypt")).thenReturn(true);

        assertThat(loginService.autenticarUsuario("romario@example.com", "senha-correta"))
                .contains(usuario);
    }

    @Test
    void rejeitaSenhaIncorreta() {
        Usuario usuario = new Usuario();
        usuario.setEmail("romario@example.com");
        usuario.setSenha("hash-bcrypt");
        when(usuarioRepository.findByEmail("romario@example.com")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("senha-errada", "hash-bcrypt")).thenReturn(false);

        assertThat(loginService.autenticarUsuario("romario@example.com", "senha-errada"))
                .isEmpty();
    }
}

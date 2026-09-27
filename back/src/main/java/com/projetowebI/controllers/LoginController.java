package com.projetowebI.controllers;

import com.projetowebI.dtos.LoginDTO;
import com.projetowebI.dtos.UsuarioDTO;
import com.projetowebI.services.impl.LoginService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @RequestMapping(method = RequestMethod.OPTIONS)
    public ResponseEntity<?> handleOptions() {
        return ResponseEntity.ok().build();
    }


    @PostMapping
    public ResponseEntity<UsuarioDTO> autenticar(@Valid @RequestBody LoginDTO loginDTO) {
        return loginService.autenticarUsuario(loginDTO.getEmail(), loginDTO.getSenha())
                .map(usuario -> ResponseEntity.ok(new UsuarioDTO(usuario)))
                .orElseGet(() -> ResponseEntity.status(401).build());
    }
}

package com.pontointeligente.ponto_inteligente.controller;

import com.pontointeligente.ponto_inteligente.dto.LoginRequest;
import com.pontointeligente.ponto_inteligente.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest req) {
        boolean autenticado = authService.autenticar(req.email(), req.senha());

        if (!autenticado) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "E-mail ou senha incorretos.");
        }

        // Retorna um "token" falso só para o frontend saber que deu certo
        return Map.of("mensagem", "Login realizado com sucesso!");
    }
    
    @PostMapping("/registro")
    public Map<String, String> registro(@RequestBody com.pontointeligente.ponto_inteligente.dto.RegistroRequest req) {
        boolean sucesso = authService.registrar(req.nome(), req.email(), req.senha());

        if (!sucesso) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este e-mail já está cadastrado.");
        }

        return Map.of("mensagem", "Usuário cadastrado com sucesso!");
    }
}
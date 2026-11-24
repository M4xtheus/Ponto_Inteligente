package com.pontointeligente.ponto_inteligente.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final JdbcTemplate jdbcTemplate;
    private final PasswordEncoder passwordEncoder;

    // O Spring injeta o PasswordEncoder automaticamente aqui
    public AuthService(JdbcTemplate jdbcTemplate, PasswordEncoder passwordEncoder) {
        this.jdbcTemplate = jdbcTemplate;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean autenticar(String email, String senhaDigitada) {
        var rows = jdbcTemplate.query(
                "SELECT senha FROM usuarios WHERE email = ?",
                (rs, n) -> rs.getString("senha"),
                email
        );

        if (rows.isEmpty()) {
            return false;
        }

        String senhaCriptografadaDoBanco = rows.get(0);
        
        // O BCrypt compara a senha digitada com o hash do banco
        return passwordEncoder.matches(senhaDigitada, senhaCriptografadaDoBanco);
    }

    public boolean registrar(String nome, String email, String senhaPlana) {
        var rows = jdbcTemplate.query(
                "SELECT id FROM usuarios WHERE email = ?",
                (rs, n) -> rs.getInt("id"),
                email
        );

        if (!rows.isEmpty()) {
            return false; // E-mail já cadastrado
        }

        // A MÁGICA ACONTECE AQUI: Criptografa antes de salvar no banco
        String senhaCriptografada = passwordEncoder.encode(senhaPlana);

        jdbcTemplate.update(
                "INSERT INTO usuarios (nome, email, senha) VALUES (?, ?, ?)",
                nome, email, senhaCriptografada // Salva o hash, não a senha pura
        );
        return true;
    }
}
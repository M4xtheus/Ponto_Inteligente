package com.pontointeligente.ponto_inteligente.service;

import com.pontointeligente.ponto_inteligente.dto.SpotResponseDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpotService {
    private final JdbcTemplate jdbcTemplate;

    public SpotService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<SpotResponseDTO> listarTodos() {
        String sql = """
            SELECT id, nome, descricao, endereco, criado_por, data_cadastro, status
            FROM pontos ORDER BY id
            """;
        return jdbcTemplate.query(sql, (rs, rowNum) -> new SpotResponseDTO(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("descricao"),
                rs.getString("endereco"),
                rs.getObject("criado_por", Integer.class),
                rs.getTimestamp("data_cadastro").toLocalDateTime(),
                rs.getString("status")
        ));
    }
}
package com.pontointeligente.ponto_inteligente.repository;

import com.pontointeligente.ponto_inteligente.entity.BoardingCall;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.Optional;

@Repository
public class BoardingCallRepository {

    private final JdbcTemplate jdbcTemplate;

    private static final RowMapper<BoardingCall> ROW_MAPPER = (rs, n) -> new BoardingCall(
            rs.getInt("id"),
            rs.getObject("ponto_id", Integer.class),
            rs.getString("placa"),
            rs.getString("nome"),
            rs.getString("tipo_veiculo"),
            rs.getString("status"),
            rs.getTimestamp("data_chamada").toLocalDateTime(),
            rs.getTimestamp("data_liberacao") == null ? null : rs.getTimestamp("data_liberacao").toLocalDateTime()
    );

    public BoardingCallRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public BoardingCall inserir(Integer pontoId, String placa, String nome, String tipoVeiculo) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO boarding_calls (ponto_id, placa, nome, tipo_veiculo) VALUES (?, ?, ?, ?)",
                    new String[]{"id"}
            );
            ps.setObject(1, pontoId);
            ps.setString(2, placa);
            ps.setString(3, nome);
            ps.setString(4, tipoVeiculo);
            return ps;
        }, keyHolder);

        Integer id = keyHolder.getKey() != null ? keyHolder.getKey().intValue() : null;
        if (id == null) throw new IllegalStateException("Falha ao recuperar ID.");

        return buscarPorId(id).orElseThrow();
    }

    public Optional<BoardingCall> buscarPorId(Integer id) {
        return jdbcTemplate.query("SELECT * FROM boarding_calls WHERE id = ?", ROW_MAPPER, id)
                .stream().findFirst();
    }

    public int cancelar(Integer id) {
        return jdbcTemplate.update(
                "UPDATE boarding_calls SET status = 'CANCELADA', data_liberacao = NOW() WHERE id = ? AND status = 'AGUARDANDO'",
                id
        );
        
    }
        // Adicione este método para listar todas as chamadas
    public java.util.List<BoardingCall> listarTodas() {
        return jdbcTemplate.query("SELECT * FROM boarding_calls ORDER BY id DESC", ROW_MAPPER);
    }

        public int concluir(Integer id) {
        return jdbcTemplate.update(
                "UPDATE boarding_calls SET status = 'CONCLUIDA', data_liberacao = NOW() WHERE id = ? AND status = 'AGUARDANDO'",
                id
        );
    }
}
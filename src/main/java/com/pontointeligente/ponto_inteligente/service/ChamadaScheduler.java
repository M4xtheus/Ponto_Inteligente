package com.pontointeligente.ponto_inteligente.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ChamadaScheduler {

    private final JdbcTemplate jdbcTemplate;

    public ChamadaScheduler(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Roda a cada 1 minuto (60000 milissegundos)
    @Scheduled(fixedRate = 60000)
    public void verificarChamadasExpiradas() {
        // O MySQL calcula: se a data_chamada for menor que (agora - 15 minutos)
        String sqlBusca = """
            SELECT id, ponto_id FROM boarding_calls 
            WHERE status = 'AGUARDANDO' 
            AND data_chamada < NOW() - INTERVAL 5 MINUTE
            """;

        var expiradas = jdbcTemplate.queryForList(sqlBusca);

        for (var chamada : expiradas) {
            Integer idChamada = (Integer) chamada.get("id");
            Integer idPonto = (Integer) chamada.get("ponto_id");

            // 1. Cancela a chamada
            jdbcTemplate.update("UPDATE boarding_calls SET status = 'CANCELADA' WHERE id = ?", idChamada);
            
            // 2. Libera a vaga
            if (idPonto != null) {
                jdbcTemplate.update("UPDATE pontos SET status = 'LIVRE' WHERE id = ?", idPonto);
            }
            
            System.out.println("⏰ Chamada " + idChamada + " cancelada automaticamente por tempo excedido.");
        }
    }
}


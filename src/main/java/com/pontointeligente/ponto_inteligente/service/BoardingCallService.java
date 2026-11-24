package com.pontointeligente.ponto_inteligente.service;

import com.pontointeligente.ponto_inteligente.dto.BoardingCallResponse;
import com.pontointeligente.ponto_inteligente.dto.CriarChamadaRequest;
import com.pontointeligente.ponto_inteligente.entity.BoardingCall;
import com.pontointeligente.ponto_inteligente.repository.BoardingCallRepository;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BoardingCallService {

    private final BoardingCallRepository repository;
    private final JdbcTemplate jdbcTemplate;

    public BoardingCallService(BoardingCallRepository repository, JdbcTemplate jdbcTemplate) {
        this.repository = repository;
        this.jdbcTemplate = jdbcTemplate;
    }

    @Transactional
    public BoardingCallResponse criar(CriarChamadaRequest req) {
        String tipo = req.tipoVeiculo() == null ? "CARRO" : req.tipoVeiculo();
        BoardingCall entity = repository.inserir(req.pontoId(), req.placa(), req.nome(), tipo);

        // Atualiza a baia para OCUPADA automaticamente
        jdbcTemplate.update("UPDATE pontos SET status = 'OCUPADA' WHERE id = ?", req.pontoId());

        return toResponse(entity);
    }
    // Método para listar todas as chamadas
    public java.util.List<BoardingCallResponse> listarTodas() {
        return repository.listarTodas()
                .stream()
                .map(this::toResponse)
                .toList();
    }
    
    @Transactional
    public BoardingCallResponse cancelar(Integer id) {
        // Busca a chamada antes de cancelar para saber qual é o ponto_id
        BoardingCall chamada = repository.buscarPorId(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamada não encontrada."));

        int linhas = repository.cancelar(id);
        if (linhas == 0) {
           throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Esta chamada já foi cancelada ou expirou.");
        }

        // Libera a vaga se ela estiver vinculada a um ponto
        if (chamada.getPontoId() != null) {
            jdbcTemplate.update("UPDATE pontos SET status = 'LIVRE' WHERE id = ?", chamada.getPontoId());
        }

        return toResponse(repository.buscarPorId(id).orElseThrow());

        
    }
    @Transactional
    public BoardingCallResponse concluir(Integer id) {
        BoardingCall chamada = repository.buscarPorId(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamada não encontrada."));

        int linhas = repository.concluir(id);
        if (linhas == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Esta chamada já foi finalizada ou expirou.");
        }

        // Libera a vaga para o próximo!
        if (chamada.getPontoId() != null) {
            jdbcTemplate.update("UPDATE pontos SET status = 'LIVRE' WHERE id = ?", chamada.getPontoId());
        }

        return toResponse(repository.buscarPorId(id).orElseThrow());
    }
    private BoardingCallResponse toResponse(BoardingCall e) {
        return new BoardingCallResponse(
                e.getId(), e.getPontoId(), e.getPlaca(), e.getNome(),
                e.getTipoVeiculo(), e.getStatus(), e.getDataChamada(), e.getDataLiberacao());
    }
}


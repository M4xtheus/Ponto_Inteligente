package com.pontointeligente.ponto_inteligente.controller;

import com.pontointeligente.ponto_inteligente.dto.BoardingCallResponse;
import com.pontointeligente.ponto_inteligente.dto.CriarChamadaRequest;
import com.pontointeligente.ponto_inteligente.service.BoardingCallService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/boarding-calls")
@CrossOrigin(origins = "*")
public class BoardingCallsController {

    private final BoardingCallService service;

    public BoardingCallsController(BoardingCallService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BoardingCallResponse criar(@Valid @RequestBody CriarChamadaRequest req) {
        return service.criar(req);
    }

    @PatchMapping("/{id}/cancel")
    public BoardingCallResponse cancelar(@PathVariable Integer id) {
        return service.cancelar(id);
    }
        @GetMapping
    public java.util.List<BoardingCallResponse> listarTodas() {
        return service.listarTodas();
    }

        @PatchMapping("/{id}/conclude")
    public BoardingCallResponse concluir(@PathVariable Integer id) {
        return service.concluir(id);
    }
}


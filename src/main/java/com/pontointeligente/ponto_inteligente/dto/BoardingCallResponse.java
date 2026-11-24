package com.pontointeligente.ponto_inteligente.dto;

import java.time.LocalDateTime;

public record BoardingCallResponse(
        Integer id,
        Integer pontoId,
        String placa,
        String nome,
        String tipoVeiculo,
        String status,
        LocalDateTime dataChamada,
        LocalDateTime dataLiberacao
) {}
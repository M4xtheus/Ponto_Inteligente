package com.pontointeligente.ponto_inteligente.dto;

import java.time.LocalDateTime;

public record SpotResponseDTO(
        Integer id,
        String nome,
        String descricao,
        String endereco,
        Integer criadoPor,
        LocalDateTime dataCadastro,
        String status // <-- O professor pediu isso!
) {}
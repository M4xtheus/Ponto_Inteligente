package com.pontointeligente.ponto_inteligente.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record CriarChamadaRequest(
        @NotNull(message = "pontoId é obrigatório")
        Integer pontoId,

        @NotBlank(message = "placa é obrigatória")
        @Pattern(regexp = "[A-Z]{3}[0-9][A-Z0-9][0-9]{2}", message = "placa inválida (padrão Mercosul)")
        String placa,

        @NotBlank(message = "nome é obrigatório")
        String nome,

        @Pattern(regexp = "CARRO|MOTO|VAN|ONIBUS", message = "tipoVeiculo inválido")
        String tipoVeiculo
) {}
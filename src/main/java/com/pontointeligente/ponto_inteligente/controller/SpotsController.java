
package com.pontointeligente.ponto_inteligente.controller;

import com.pontointeligente.ponto_inteligente.dto.SpotResponseDTO;
import com.pontointeligente.ponto_inteligente.service.SpotService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/spots")
@CrossOrigin(origins = "*")
public class SpotsController {

    private final SpotService spotService;

    public SpotsController(SpotService spotService) {
        this.spotService = spotService;
    }

    @GetMapping
    public List<SpotResponseDTO> listarSpots() {
        return spotService.listarTodos();
    }
}
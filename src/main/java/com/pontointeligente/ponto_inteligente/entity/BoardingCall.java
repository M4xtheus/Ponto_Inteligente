package com.pontointeligente.ponto_inteligente.entity;

import java.time.LocalDateTime;

public class BoardingCall {
    private Integer id;
    private Integer pontoId;
    private String placa;
    private String nome;
    private String tipoVeiculo;
    private String status;
    private LocalDateTime dataChamada;
    private LocalDateTime dataLiberacao;

    public BoardingCall(Integer id, Integer pontoId, String placa, String nome,
                        String tipoVeiculo, String status,
                        LocalDateTime dataChamada, LocalDateTime dataLiberacao) {
        this.id = id;
        this.pontoId = pontoId;
        this.placa = placa;
        this.nome = nome;
        this.tipoVeiculo = tipoVeiculo;
        this.status = status;
        this.dataChamada = dataChamada;
        this.dataLiberacao = dataLiberacao;
    }

    // Getters
    public Integer getId() { return id; }
    public Integer getPontoId() { return pontoId; }
    public String getPlaca() { return placa; }
    public String getNome() { return nome; }
    public String getTipoVeiculo() { return tipoVeiculo; }
    public String getStatus() { return status; }
    public LocalDateTime getDataChamada() { return dataChamada; }
    public LocalDateTime getDataLiberacao() { return dataLiberacao; }
}
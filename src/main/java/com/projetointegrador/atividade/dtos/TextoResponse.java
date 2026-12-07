package com.projetointegrador.atividade.dtos;

public record TextoResponse(
    Long id,
    String nome,
    Integer linhas,
    Integer colunas,
    Long usuarioId
) {}
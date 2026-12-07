package com.projetointegrador.atividade.dtos;

public record CalculoResponse(
    Long id,
    Integer quantidadePags,
    Long usuarioId,
    Long textoId,
    Long padraoId
) {}
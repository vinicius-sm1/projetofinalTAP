package com.projetointegrador.atividade.dtos;

public record PadraoResponse(
    Long id,
    String nome,
    String papel,
    Long contracao,
    Long margem,
    Long usuarioId
) {}
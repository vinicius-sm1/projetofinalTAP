package com.projetointegrador.atividade.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CalculoRequest(
    @NotNull(message = "Quantidade de páginas obrigatória")
    @PositiveOrZero(message = "Quantidade de páginas não pode ser negativa")
    Integer quantidadePags,
    @NotNull(message = "Usuário obrigatório")
    Long usuarioId,
    @NotNull(message = "Texto obrigatório")
    Long textoId,
    @NotNull(message = "Padrão obrigatório")
    Long padraoId
) {}
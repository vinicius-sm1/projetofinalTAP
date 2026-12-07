package com.projetointegrador.atividade.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TextoRequest(
    @NotBlank(message = "Nome obrigatório")
    String nome,
    @NotNull(message = "Linhas obrigatório")
    @Positive(message = "Linhas deve ser maior que zero")
    Integer linhas,
    @NotNull(message = "Colunas obrigatório")
    @Positive(message = "Colunas deve ser maior que zero")
    Integer colunas,
    @NotNull(message = "Usuário obrigatório")
    Long usuarioId
) {}
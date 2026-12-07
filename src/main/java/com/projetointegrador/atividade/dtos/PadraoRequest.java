package com.projetointegrador.atividade.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PadraoRequest(
    @NotBlank(message = "Nome obrigatório")
    String nome,
    String papel,
    @NotNull(message = "Contração obrigatória")
    @Min(value = 1, message = "Contração deve ser 1 ou 2")
    @Max(value = 2, message = "Contração deve ser 1 ou 2")
    Long contracao,
    Long margem,
    @NotNull(message = "Usuário obrigatório")
    Long usuarioId
) {}
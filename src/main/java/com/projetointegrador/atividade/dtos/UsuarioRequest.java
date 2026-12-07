package com.projetointegrador.atividade.dtos;

import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(
    @NotBlank (message = "Nome obrigatório")
    String nome
) {



}

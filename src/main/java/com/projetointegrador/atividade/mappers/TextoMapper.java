package com.projetointegrador.atividade.mappers;

import com.projetointegrador.atividade.dtos.TextoRequest;
import com.projetointegrador.atividade.dtos.TextoResponse;
import com.projetointegrador.atividade.entities.Texto;
import com.projetointegrador.atividade.entities.Usuario;

public class TextoMapper {

    public static Texto toEntity(TextoRequest request, Usuario usuario) {
        Texto t = new Texto();
        t.setNome(request.nome());
        t.setLinhas(request.linhas());
        t.setColunas(request.colunas());
        t.setUsuario(usuario);
        return t;
    }

    public static TextoResponse toDTO(Texto t) {
        return new TextoResponse(
            t.getId(),
            t.getNome(),
            t.getLinhas(),
            t.getColunas(),
            t.getUsuario().getId()
        );
    }
}
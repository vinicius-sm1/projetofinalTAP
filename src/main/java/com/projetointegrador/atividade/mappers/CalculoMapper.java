package com.projetointegrador.atividade.mappers;

import com.projetointegrador.atividade.dtos.CalculoRequest;
import com.projetointegrador.atividade.dtos.CalculoResponse;
import com.projetointegrador.atividade.entities.Calculo;
import com.projetointegrador.atividade.entities.Padrao;
import com.projetointegrador.atividade.entities.Texto;
import com.projetointegrador.atividade.entities.Usuario;

public class CalculoMapper {

    public static Calculo toEntity(CalculoRequest request, Usuario usuario, Texto texto, Padrao padrao) {
        Calculo c = new Calculo();
        c.setQuantidadePags(request.quantidadePags());
        c.setUsuario(usuario);
        c.setTexto(texto);
        c.setPadrao(padrao);
        return c;
    }

    public static CalculoResponse toDTO(Calculo c) {
        return new CalculoResponse(
            c.getId(),
            c.getQuantidadePags(),
            c.getUsuario().getId(),
            c.getTexto().getId(),
            c.getPadrao().getId()
        );
    }
}
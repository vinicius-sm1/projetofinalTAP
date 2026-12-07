package com.projetointegrador.atividade.mappers;

import com.projetointegrador.atividade.dtos.PadraoRequest;
import com.projetointegrador.atividade.dtos.PadraoResponse;
import com.projetointegrador.atividade.entities.Padrao;
import com.projetointegrador.atividade.entities.Usuario;

public class PadraoMapper {

    public static Padrao toEntity(PadraoRequest request, Usuario usuario) {
        Padrao p = new Padrao();
        p.setNome(request.nome());
        p.setPapel(request.papel());
        p.setContracao(request.contracao());
        p.setMargem(request.margem());
        p.setUsuario(usuario);
        return p;
    }

    public static PadraoResponse toDTO(Padrao p) {
        return new PadraoResponse(
            p.getId(),
            p.getNome(),
            p.getPapel(),
            p.getContracao(),
            p.getMargem(),
            p.getUsuario().getId()
        );
    }
}
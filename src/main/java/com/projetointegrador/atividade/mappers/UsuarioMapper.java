package com.projetointegrador.atividade.mappers;

import com.projetointegrador.atividade.dtos.UsuarioRequest;
import com.projetointegrador.atividade.dtos.UsuarioResponse;
import com.projetointegrador.atividade.entities.Usuario;

public class UsuarioMapper {
    public static Usuario toEntity(UsuarioRequest request){
        Usuario u = new Usuario();
        u.setNome(request.nome());
        return u;
}

public static UsuarioResponse toDTO(Usuario usuario)
{
    return new UsuarioResponse(
        usuario.getId(),
        usuario.getNome()
      
    );
}
}

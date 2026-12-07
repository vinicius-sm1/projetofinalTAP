package com.projetointegrador.atividade.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetointegrador.atividade.dtos.UsuarioRequest;
import com.projetointegrador.atividade.dtos.UsuarioResponse;
import com.projetointegrador.atividade.entities.Usuario;
import com.projetointegrador.atividade.mappers.UsuarioMapper;
import com.projetointegrador.atividade.repositories.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service 
public class UsuarioService {
    
    @Autowired
    private UsuarioRepository repository;

    public List<UsuarioResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(UsuarioMapper::toDTO)
                         .toList();
    }

    public UsuarioResponse findById(Long id) {
        return repository.findById(id)
                         .map(UsuarioMapper::toDTO)
                         .orElseThrow(() -> new EntityNotFoundException("Usuario não cadastrado"));
    }


    public void deleteById(Long id)
    {
        if(repository.existsById(id))
            repository.deleteById(id);
        else
           throw new EntityNotFoundException("Usuario não cadastrado");
    }

    public UsuarioResponse save(UsuarioRequest usuario)
    {
        Usuario u = repository.save(UsuarioMapper.toEntity(usuario));
         return UsuarioMapper.toDTO(u);
    }

    public void update(UsuarioRequest usuario, Long id)
    {
        Usuario u  = repository.findById(id)
                               .orElseThrow(() -> new EntityNotFoundException("Usuario não cadastrado"));
                        
        u.setNome(usuario.nome());

        repository.save(u);


    }
}

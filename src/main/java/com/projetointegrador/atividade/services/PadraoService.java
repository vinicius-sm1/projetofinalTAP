package com.projetointegrador.atividade.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetointegrador.atividade.dtos.PadraoRequest;
import com.projetointegrador.atividade.dtos.PadraoResponse;
import com.projetointegrador.atividade.entities.Padrao;
import com.projetointegrador.atividade.entities.Usuario;
import com.projetointegrador.atividade.mappers.PadraoMapper;
import com.projetointegrador.atividade.repositories.PadraoRepository;
import com.projetointegrador.atividade.repositories.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PadraoService {

    @Autowired
    private PadraoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<PadraoResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(PadraoMapper::toDTO)
                         .toList();
    }

    public List<PadraoResponse> findByUsuarioId(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId))
            throw new EntityNotFoundException("Usuario não cadastrado");

        return repository.findByUsuarioId(usuarioId)
                         .stream()
                         .map(PadraoMapper::toDTO)
                         .toList();
    }

    public PadraoResponse findById(Long id) {
        return repository.findById(id)
                         .map(PadraoMapper::toDTO)
                         .orElseThrow(() -> new EntityNotFoundException("Padrao não cadastrado"));
    }

    public void deleteById(Long id) {
        if (repository.existsById(id))
            repository.deleteById(id);
        else
            throw new EntityNotFoundException("Padrao não cadastrado");
    }

    public PadraoResponse save(PadraoRequest request) {
        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario não cadastrado"));

        Padrao p = repository.save(PadraoMapper.toEntity(request, usuario));
        return PadraoMapper.toDTO(p);
    }

    public void update(PadraoRequest request, Long id) {
        Padrao p = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Padrao não cadastrado"));

        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario não cadastrado"));

        p.setNome(request.nome());
        p.setPapel(request.papel());
        p.setContracao(request.contracao());
        p.setMargem(request.margem());
        p.setUsuario(usuario);

        repository.save(p);
    }
}
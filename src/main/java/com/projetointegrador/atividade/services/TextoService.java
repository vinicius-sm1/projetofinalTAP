package com.projetointegrador.atividade.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetointegrador.atividade.dtos.TextoRequest;
import com.projetointegrador.atividade.dtos.TextoResponse;
import com.projetointegrador.atividade.entities.Texto;
import com.projetointegrador.atividade.entities.Usuario;
import com.projetointegrador.atividade.mappers.TextoMapper;
import com.projetointegrador.atividade.repositories.TextoRepository;
import com.projetointegrador.atividade.repositories.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TextoService {

    @Autowired
    private TextoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<TextoResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(TextoMapper::toDTO)
                         .toList();
    }

    public List<TextoResponse> findByUsuarioId(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId))
            throw new EntityNotFoundException("Usuario não cadastrado");

        return repository.findByUsuarioId(usuarioId)
                         .stream()
                         .map(TextoMapper::toDTO)
                         .toList();
    }

    public TextoResponse findById(Long id) {
        return repository.findById(id)
                         .map(TextoMapper::toDTO)
                         .orElseThrow(() -> new EntityNotFoundException("Texto não cadastrado"));
    }

    public void deleteById(Long id) {
        if (repository.existsById(id))
            repository.deleteById(id);
        else
            throw new EntityNotFoundException("Texto não cadastrado");
    }

    public TextoResponse save(TextoRequest request) {
        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario não cadastrado"));

        Texto t = repository.save(TextoMapper.toEntity(request, usuario));
        return TextoMapper.toDTO(t);
    }

    public void update(TextoRequest request, Long id) {
        Texto t = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Texto não cadastrado"));

        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(() -> new EntityNotFoundException("Usuario não cadastrado"));

        t.setNome(request.nome());
        t.setLinhas(request.linhas());
        t.setColunas(request.colunas());
        t.setUsuario(usuario);

        repository.save(t);
    }
}
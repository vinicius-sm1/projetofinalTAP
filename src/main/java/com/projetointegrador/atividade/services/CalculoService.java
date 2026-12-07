package com.projetointegrador.atividade.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetointegrador.atividade.dtos.CalculoRequest;
import com.projetointegrador.atividade.dtos.CalculoResponse;
import com.projetointegrador.atividade.entities.Calculo;
import com.projetointegrador.atividade.entities.Padrao;
import com.projetointegrador.atividade.entities.Texto;
import com.projetointegrador.atividade.entities.Usuario;
import com.projetointegrador.atividade.mappers.CalculoMapper;
import com.projetointegrador.atividade.repositories.CalculoRepository;
import com.projetointegrador.atividade.repositories.PadraoRepository;
import com.projetointegrador.atividade.repositories.TextoRepository;
import com.projetointegrador.atividade.repositories.UsuarioRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CalculoService {

    @Autowired
    private CalculoRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TextoRepository textoRepository;

    @Autowired
    private PadraoRepository padraoRepository;

    public List<CalculoResponse> findAll() {
        return repository.findAll()
                         .stream()
                         .map(CalculoMapper::toDTO)
                         .toList();
    }

    public List<CalculoResponse> findByUsuarioId(Long usuarioId) {
        if (!usuarioRepository.existsById(usuarioId))
            throw new EntityNotFoundException("Usuario não cadastrado");
        return repository.findByUsuarioId(usuarioId)
                         .stream()
                         .map(CalculoMapper::toDTO)
                         .toList();
    }

    public List<CalculoResponse> findByTextoId(Long textoId) {
        if (!textoRepository.existsById(textoId))
            throw new EntityNotFoundException("Texto não cadastrado");
        return repository.findByTextoId(textoId)
                         .stream()
                         .map(CalculoMapper::toDTO)
                         .toList();
    }

    public List<CalculoResponse> findByPadraoId(Long padraoId) {
        if (!padraoRepository.existsById(padraoId))
            throw new EntityNotFoundException("Padrao não cadastrado");
        return repository.findByPadraoId(padraoId)
                         .stream()
                         .map(CalculoMapper::toDTO)
                         .toList();
    }

    public CalculoResponse findById(Long id) {
        return repository.findById(id)
                         .map(CalculoMapper::toDTO)
                         .orElseThrow(() -> new EntityNotFoundException("Calculo não cadastrado"));
    }

    public void deleteById(Long id) {
        if (repository.existsById(id))
            repository.deleteById(id);
        else
            throw new EntityNotFoundException("Calculo não cadastrado");
    }

    public CalculoResponse save(CalculoRequest request) {
        Usuario usuario = buscarUsuario(request.usuarioId());
        Texto texto = buscarTexto(request.textoId());
        Padrao padrao = buscarPadrao(request.padraoId());

        Calculo c = repository.save(CalculoMapper.toEntity(request, usuario, texto, padrao));
        return CalculoMapper.toDTO(c);
    }

    public void update(CalculoRequest request, Long id) {
        Calculo c = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Calculo não cadastrado"));

        c.setQuantidadePags(request.quantidadePags());
        c.setUsuario(buscarUsuario(request.usuarioId()));
        c.setTexto(buscarTexto(request.textoId()));
        c.setPadrao(buscarPadrao(request.padraoId()));

        repository.save(c);
    }

    private Usuario buscarUsuario(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuario não cadastrado"));
    }

    private Texto buscarTexto(Long id) {
        return textoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Texto não cadastrado"));
    }

    private Padrao buscarPadrao(Long id) {
        return padraoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Padrao não cadastrado"));
    }
}
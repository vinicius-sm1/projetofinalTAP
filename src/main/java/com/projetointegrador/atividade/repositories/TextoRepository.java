package com.projetointegrador.atividade.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetointegrador.atividade.entities.Texto;

public interface TextoRepository extends JpaRepository<Texto, Long> {
    List<Texto> findByUsuarioId(Long usuarioId);
}
package com.projetointegrador.atividade.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetointegrador.atividade.entities.Padrao;

public interface PadraoRepository extends JpaRepository<Padrao, Long> {
    List<Padrao> findByUsuarioId(Long usuarioId);
}
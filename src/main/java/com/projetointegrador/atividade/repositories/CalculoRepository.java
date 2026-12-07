package com.projetointegrador.atividade.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetointegrador.atividade.entities.Calculo;

public interface CalculoRepository extends JpaRepository<Calculo, Long> {
    List<Calculo> findByUsuarioId(Long usuarioId);
    List<Calculo> findByTextoId(Long textoId);
    List<Calculo> findByPadraoId(Long padraoId);
}
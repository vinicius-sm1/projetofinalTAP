package com.projetointegrador.atividade.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetointegrador.atividade.entities.Usuario;


public interface UsuarioRepository extends JpaRepository<Usuario,Long>{
    
}

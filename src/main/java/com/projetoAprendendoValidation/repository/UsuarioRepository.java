package com.projetoAprendendoValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoAprendendoValidation.entities.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{

}

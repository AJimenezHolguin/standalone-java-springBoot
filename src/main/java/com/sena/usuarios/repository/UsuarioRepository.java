package com.sena.usuarios.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sena.usuarios.entity.Usuario;

/**
 * Repositorio encargado de las operaciones
 * de acceso a datos para la entidad Usuario.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
package com.sena.usuarios.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sena.usuarios.entity.Usuario;
import com.sena.usuarios.repository.UsuarioRepository;

/**
 * Servicio para gestionar usuarios.
 */
@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    /**
     * Obtiene todos los usuarios.
     */
    public List<Usuario> listarUsuarios() {
        return repository.findAll();
    }

    /**
     * Guarda un usuario.
     */
    public Usuario guardarUsuario(Usuario usuario) {
        return repository.save(usuario);
    }
}
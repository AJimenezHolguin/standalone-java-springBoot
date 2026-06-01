package com.sena.usuarios.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.sena.usuarios.entity.Usuario;
import com.sena.usuarios.service.UsuarioService;

/**
 * Controlador REST para usuarios.
 */
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    /**
     * GET
     * Obtiene todos los usuarios.
     */
    @GetMapping
    public List<Usuario> listarUsuarios() {
        return service.listarUsuarios();
    }

    /**
     * POST
     * Guarda un nuevo usuario.
     */
    @PostMapping
    public Usuario guardarUsuario(@RequestBody Usuario usuario) {
        return service.guardarUsuario(usuario);
    }
}
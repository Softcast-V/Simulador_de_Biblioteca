package com.lunallena.septiembre.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lunallena.septiembre.model.Usuario;
import com.lunallena.septiembre.repository.RepositorioUsuarios;

@RestController
@RequestMapping("/usuarios")

public class ControllerUsuarios {

    @Autowired
    private RepositorioUsuarios repositorioUsuarios;

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return repositorioUsuarios.findAll();
    }

    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return repositorioUsuarios.save(usuario);
    }
}

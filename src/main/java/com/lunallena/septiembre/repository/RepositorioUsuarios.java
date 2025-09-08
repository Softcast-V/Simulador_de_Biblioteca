package com.lunallena.septiembre.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lunallena.septiembre.model.Usuario;


public interface RepositorioUsuarios extends JpaRepository<Usuario, Long> {

}

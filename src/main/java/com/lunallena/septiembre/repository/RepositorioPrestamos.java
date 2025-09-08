package com.lunallena.septiembre.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lunallena.septiembre.model.Prestamo;

public interface RepositorioPrestamos extends JpaRepository<Prestamo, Long> {

    int countByUsuario_Id(Long usuarioId);

    boolean existsByLibro_Id(Long libroId);

}

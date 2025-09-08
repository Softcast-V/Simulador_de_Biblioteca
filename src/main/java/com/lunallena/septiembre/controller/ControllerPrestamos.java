package com.lunallena.septiembre.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lunallena.septiembre.model.Libros;
import com.lunallena.septiembre.model.Prestamo;
import com.lunallena.septiembre.repository.RepositorioPrestamos;

@RestController
@RequestMapping("/prestamos")
public class ControllerPrestamos {

    @Autowired
    private RepositorioPrestamos repositorioPrestamos;

    @PostMapping
    public Prestamo registrarPrestamo(@RequestBody Prestamo prestamo) {
        // Verificar si el libro ya está prestado
        if (repositorioPrestamos.existsByLibro_Id(prestamo.getLibro().getId())) {
            throw new RuntimeException("El libro ya está prestado.");
        }

        // Marcar el libro como no disponible
        Libros libro = prestamo.getLibro();
        libro.setDisponibilidad(false);

        return repositorioPrestamos.save(prestamo);
    }

    // consultar prestamos
    @GetMapping("/{id}")
    public Prestamo consultarPrestamo(@PathVariable Long id) {
        return repositorioPrestamos.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el prestamo con el ID " + id));
    }

}

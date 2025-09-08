package com.lunallena.septiembre.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lunallena.septiembre.model.Libros;
import com.lunallena.septiembre.repository.RepositorioBiblioteca;

@RestController
@RequestMapping("/libros")

public class ControllerLibros {

    @Autowired
    private RepositorioBiblioteca repositorioBiblioteca;

    @GetMapping
    public List<Libros> getAllLibros() {
        return repositorioBiblioteca.findAll();

    }

    @GetMapping("/{id}")
    public String leerLibro(@PathVariable Long id) {
        Libros libro = repositorioBiblioteca.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el libro con el ID: " + id));
        libro.getTitulo();
        return "Usted escogio el libro con ID: " + id;
    }

    @PostMapping
    public Libros crearLibro(@RequestBody Libros libro) {

        return repositorioBiblioteca.save(libro);
    }

    @PutMapping("/{id}")
    public Libros actualizarLibros(@PathVariable Long id, @RequestBody Libros detallesLibro) {
        Libros libro = repositorioBiblioteca.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el libro con el ID: " + id));

        libro.setTitulo(detallesLibro.getTitulo());
        libro.setAutor(detallesLibro.getAutor());
        libro.setAnio(detallesLibro.getAnio());
        libro.setDisponibilidad(detallesLibro.isDisponibilidad());

        return repositorioBiblioteca.save(libro);

    }

    @DeleteMapping("/{id}")
    public String borrarLibro(@PathVariable Long id) {
        Libros libro = repositorioBiblioteca.findById(id)
                .orElseThrow(() -> new RuntimeException("No se encontro el libro con el ID: " + id));

        repositorioBiblioteca.delete(libro);
        return "El libro con el ID: " + id + " fue eliminado correctamente";
    }

}

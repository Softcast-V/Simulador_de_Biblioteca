package com.lunallena.septiembre.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lunallena.septiembre.model.Libros;
import com.lunallena.septiembre.model.Prestamo;
import com.lunallena.septiembre.model.Usuario;
import com.lunallena.septiembre.repository.RepositorioBiblioteca;
import com.lunallena.septiembre.repository.RepositorioPrestamos;
import com.lunallena.septiembre.repository.RepositorioUsuarios;

@Service
public class PrestamoService {

    @Autowired
    private RepositorioPrestamos repositorioPrestamos;

    @Autowired
    private RepositorioUsuarios repositorioUsuarios;

    @Autowired
    private RepositorioBiblioteca repositorioBiblioteca;

    public Prestamo crearPrestamo(Long usuarioId, Long libroId) {
        Usuario usuario = repositorioUsuarios.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Libros libro = repositorioBiblioteca.findById(libroId)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        if (repositorioPrestamos.countByUsuario_Id(usuarioId) >= 3) {
            throw new RuntimeException("Usuario ya tiene 3 prestamos activos");
        }

        if (repositorioPrestamos.existsByLibro_Id(libroId)) {
            throw new RuntimeException("Libro ya prestado");
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setUsuario(usuario);
        prestamo.setLibro(libro);
        prestamo.setFechaPrestamo(LocalDate.now());

        return repositorioPrestamos.save(prestamo);

    }

}

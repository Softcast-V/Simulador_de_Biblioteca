package com.lunallena.septiembre.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.lunallena.septiembre.model.Libros;

public interface RepositorioBiblioteca extends JpaRepository<Libros, Long> {

 

}

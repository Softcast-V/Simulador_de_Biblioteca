package com.lunallena.septiembre.dto;

public class LibroDTO {
    private Long id;
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponibilidad;

    public LibroDTO() {
    }

    public LibroDTO(Long id, String titulo, String autor, int anio, boolean disponibilidad) {
        this.id = id;
        this.autor = autor;
        this.titulo = titulo;
        this.anio = anio;
        this.disponibilidad = disponibilidad;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public boolean isDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    

}

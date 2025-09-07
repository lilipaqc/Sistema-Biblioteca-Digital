/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecadigital;

import java.util.Objects;

// @author USER
 
// Clase inmutable para los libros.
final class Libro {
    // Atributos privados y finales para que no cambien.
    private final String isbn;
    private final String titulo;
    private final String autor;
    private final String categoria;

    // Constructor que inicializa el libro.
    public Libro(String isbn, String titulo, String autor, String categoria) {
        
        //validación de datos
        if (isbn == null || isbn.trim().isEmpty() || titulo == null || titulo.trim().isEmpty() ||
            autor == null || autor.trim().isEmpty() || categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("Todos los campos de Libro son obligatorios.");
        }
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
    }

    //Get para acceder a los datos sin set
    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getCategoria() { return categoria; }

    // Métodos para usar la clase en HashMaps y HashSets.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return Objects.equals(isbn, libro.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "Libro{" +
               "isbn='" + isbn + '\'' +
               ", titulo='" + titulo + '\'' +
               ", autor='" + autor + '\'' +
               ", categoria='" + categoria + '\'' +
               '}';
    }
}

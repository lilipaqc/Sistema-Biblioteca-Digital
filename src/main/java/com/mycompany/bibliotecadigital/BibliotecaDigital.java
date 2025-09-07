/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.bibliotecadigital;

import java.util.List;

//@author USER

public class BibliotecaDigital {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        // Registrar usuarios
        biblioteca.registrarUsuario(new Usuario("U1", "Ana"));
        biblioteca.registrarUsuario(new Usuario("U2", "Luis"));
        System.out.println("--------------------");

        // Añadir libros
        biblioteca.anadirLibro(new Libro("ISBN-001", "Cálculo de una Variable", "James Stewart", "Matemáticas"));
        biblioteca.anadirLibro(new Libro("ISBN-002", "Química la Ciencia Central", "Theodore L. Brown", "Química"));
        System.out.println("--------------------");

        // Prestar libros
        biblioteca.prestarLibro("U1", "ISBN-001");
        biblioteca.prestarLibro("U2", "ISBN-002");
        System.out.println("--------------------");

        // Listar prestados
        System.out.println("Libros prestados a U1: " + biblioteca.listarPrestados("U1"));
        System.out.println("--------------------");

        // Devolver un libro
        biblioteca.devolverLibro("U1", "ISBN-001");
        System.out.println("--------------------");

        // Buscar libros
        System.out.println("Buscando por autor 'Brown': " + biblioteca.buscarPorAutor("Brown"));
        System.out.println("--------------------");
        System.out.println("Buscando por categoría 'Matemáticas': " + biblioteca.buscarPorCategoria("Matemáticas"));
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecadigital;

import java.util.*;
import java.util.stream.Collectors;

// @author USER
 
// Clase para gestionar el sistema de la biblioteca.
class Biblioteca {
    //mapas y set para buscar rápido y sin duplicados
    private final Map<String, Libro> catalogoPorIsbn;
    private final Map<String, Usuario> usuariosPorId;
    private final Set<String> isbnsPrestados;

    //constructor que inicializa las colecciones
    public Biblioteca() {
        this.catalogoPorIsbn = new HashMap<>();
        this.usuariosPorId = new HashMap<>();
        this.isbnsPrestados = new HashSet<>();
    }

    //Métodos para las funcionalidades de la biblioteca

    //agregamos funciones para Libros
    public void anadirLibro(Libro libro) {
        if (catalogoPorIsbn.containsKey(libro.getIsbn())) {
            System.out.println("Error: El libro con ISBN " + libro.getIsbn() + " ya existe.");
        } else {
            catalogoPorIsbn.put(libro.getIsbn(), libro);
            System.out.println("Libro añadido: " + libro.getTitulo());
        }
    }

    public void quitarLibro(String isbn) {
        if (!catalogoPorIsbn.containsKey(isbn)) 
        {
            System.out.println("Error: Libro no encontrado.");
        } else if (isbnsPrestados.contains(isbn)) {
            System.out.println("Error: El libro está prestado y no se puede eliminar.");
        } else {
            catalogoPorIsbn.remove(isbn);
            System.out.println("Libro con ISBN " + isbn + " eliminado.");
        }
    }

    //añadimos funciones para usuarios
    public void registrarUsuario(Usuario usuario) {
        if (usuariosPorId.containsKey(usuario.getId())) {
            System.out.println("Error: El usuario con ID " + usuario.getId() + " ya existe.");
        } else {
            usuariosPorId.put(usuario.getId(), usuario);
            System.out.println("Usuario registrado: " + usuario.getNombre());
        }
    }

    public void darBajaUsuario(String id) {
        if (!usuariosPorId.containsKey(id)) {
            System.out.println("Error: Usuario no encontrado.");
        } else {
            usuariosPorId.remove(id);
            System.out.println("Usuario con ID " + id + " dado de baja.");
        }
    }

    //Funciones para Préstamos
    public void prestarLibro(String idUsuario, String isbn) {
        if (!usuariosPorId.containsKey(idUsuario)) { System.out.println("Error: Usuario no encontrado."); return; }
        if (!catalogoPorIsbn.containsKey(isbn)) { System.out.println("Error: Libro no encontrado."); return; }
        if (isbnsPrestados.contains(isbn)) { System.out.println("Error: El libro ya está prestado."); return; }

        Usuario usuario = usuariosPorId.get(idUsuario);
        usuario.getIsbnsPrestados().add(isbn);
        isbnsPrestados.add(isbn);
        
        //muestra el nombre del usuario y el título del libro
        Libro libro = catalogoPorIsbn.get(isbn);
        System.out.println("Libro '" + libro.getTitulo() + "' prestado a '" + usuario.getNombre() + "'.");
    }

    public void devolverLibro(String idUsuario, String isbn) {
        if (!usuariosPorId.containsKey(idUsuario)) { System.out.println("Error: Usuario no encontrado."); return; }
        Usuario usuario = usuariosPorId.get(idUsuario);
        if (!isbnsPrestados.contains(isbn) || !usuario.getIsbnsPrestados().contains(isbn)) {
            System.out.println("Error: El libro no se encontraba prestado a este usuario.");
            return;
        }

        usuario.getIsbnsPrestados().remove(isbn);
        isbnsPrestados.remove(isbn);

        //Se muestra el nombre del usuario y el título del libro
        Libro libro = catalogoPorIsbn.get(isbn);
        System.out.println("Libro '" + libro.getTitulo() + "' devuelto por '" + usuario.getNombre() + "'.");
    }

    //Agregamos unas funciones para búsqueda
    public List<Libro> buscarPorTitulo(String texto) {
        return catalogoPorIsbn.values().stream()
                .filter(libro -> libro.getTitulo().toLowerCase().contains(texto.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarPorAutor(String texto) {
        return catalogoPorIsbn.values().stream()
                .filter(libro -> libro.getAutor().toLowerCase().contains(texto.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarPorCategoria(String texto) {
        return catalogoPorIsbn.values().stream()
                .filter(libro -> libro.getCategoria().toLowerCase().contains(texto.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<String> listarPrestados(String idUsuario) {
        if (!usuariosPorId.containsKey(idUsuario)) {
            System.out.println("Error: Usuario no encontrado.");
            return Collections.emptyList();
        }
        return usuariosPorId.get(idUsuario).getIsbnsPrestados();
    }
}



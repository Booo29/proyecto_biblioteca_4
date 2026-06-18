package model;

import enums.CategoriaLibro;

public class Libro extends MaterialBiblioteca {

    private int cantidadPaginas;


    public Libro( String titulo, Autor autor, int cantidadPaginas) {
        super(titulo, autor);
        this.cantidadPaginas = cantidadPaginas;
    }



    @Override
    public void prestar() {
        disponible = false;
        System.out.println("Libro Prestado");
    }

    @Override
    public void devolver() {
        disponible = true;
        System.out.println("Libro devuelto");
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("""
                ====LIBRO====
                ID: %d
                Titulo: %s
                Autor: %s
                Paginas: %d
                Disponible: %s
                """.formatted(
                        id,
                        titulo,
                        autor,
                        cantidadPaginas,
                        disponible ? "Si" : "No"
        ));
    }
}

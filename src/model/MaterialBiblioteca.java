package model;

import interfaces.Prestable;

public abstract class MaterialBiblioteca implements Prestable{

    private static int contadorMateriales = 0;

        protected final int id;

        protected String titulo;

        protected boolean disponible;

        protected Autor autor;

    public MaterialBiblioteca(String titulo, Autor autor) {
        contadorMateriales++;
        this.id = contadorMateriales;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public final void mostrarCodigo(){
        System.out.print(
                "Codigo interno: MAT-" + id
        );
    }

    public abstract void mostrarInformacion();
}

package model;

public class Bibliotecario extends Persona{

    private int experiencia;

    public Bibliotecario(String nombre, String identificacion, int experiencia) {
        super(nombre, identificacion);
        this.experiencia = experiencia;
    }

    @Override
    public void mostrarRol() {
        System.out.println(
                        nombre +
                        " , es es bibliotecario con: " +
                        experiencia +
                        " años de experiencia"
        );
    }

    @Override
    public String toString() {
        return """
                ===Bibliotecario===
                Nombre: %s
                ID: %s
                Experiencia: %d
                """.formatted(
                nombre,
                identificacion,
                experiencia
        );
    }
}

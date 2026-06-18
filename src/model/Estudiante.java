package model;

public class Estudiante extends Persona{

    private String carrera;

    public Estudiante(String nombre, String identificacion, String carrera){
        super(nombre, identificacion);
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    @Override
    public void mostrarRol() {
        System.out.println(
                nombre + " , es estudiante de la carrera: " + carrera
        );
    }

    @Override
    public String toString() {
        return """
                ===Estudiante===
                Nombre: %s
                ID: %s
                Carrera: %s
                """.formatted(
                        nombre,
                        identificacion,
                        carrera
        );
    }
}

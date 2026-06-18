import enums.CategoriaLibro;
import model.*;
import service.Biblioteca;
import ui.VentanaPrincipal;

import javax.swing.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        Autor autor1 = new Autor(
                "Miguel de Cervantes",
                "Español"
        );

        Autor autor2 = new Autor(
                "Daniel Defoe",
                "Ingles"
        );

        MaterialBiblioteca material1 =
                new Libro(
                        "Don Quijote de la mancha",
                        autor1,
                        450
                );

        MaterialBiblioteca material2 =
                new Libro(
                        "Historia general de los piratas",
                        autor2,
                        800
                );

        biblioteca.agregarMaterial(material1);
        biblioteca.agregarMaterial(material2);


        Estudiante estudiante1 =
                new Estudiante(
                        "Joshua",
                        "11111111",
                        "Ingenieria en Sistemas"
                );

        Bibliotecario bibliotecario1 =
                new Bibliotecario(
                        "Jonathan",
                        "2222222",
                        10
                );

        estudiante1.mostrarRol();

        bibliotecario1.mostrarRol();

        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana =
                    new VentanaPrincipal(biblioteca);

            ventana.setVisible(true);
        });
    }
}
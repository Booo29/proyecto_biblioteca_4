package ui;
import javax.swing.*;

import service.Biblioteca;
import model.MaterialBiblioteca;

public class VentanaPrincipal extends JFrame {

    private Biblioteca biblioteca;

    private JTextArea txtMateriales;

    private JButton btnMostrar;

    private JButton btnPrestar;

    public VentanaPrincipal(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;

        configurarVentana();

        crearComponentes();
    }

    private void configurarVentana() {
        setTitle("Sistema de Biblioteca");

        setSize(700, 500);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);
    }

    private void crearComponentes(){
        JLabel lblTitulo = new JLabel("Gestión de Biblioteca");
        lblTitulo.setBounds(250,20,200,30);
        add(lblTitulo);

        btnMostrar = new JButton("Mostrar materiales");
        btnMostrar.setBounds(50,70,200,40);
        add(btnMostrar);

        btnPrestar = new JButton("Prestar materiales");
        btnPrestar.setBounds(300,70,200,40);
        add(btnPrestar);

        txtMateriales = new JTextArea();

        JScrollPane scroll = new JScrollPane(txtMateriales);

        scroll.setBounds(50,150,550,250);
        add(scroll);

        eventos();

        }

        private void eventos() {
            btnMostrar.addActionListener(e ->{
                txtMateriales.setText("");

                for(MaterialBiblioteca material: biblioteca.obtenerMateriales()) {
                    txtMateriales.append(
                            material.getId()
                            + " - "
                            + material.getTitulo()
                            +"\n"
                    );
                }
            });

            btnPrestar.addActionListener(e ->{
                String entrada = JOptionPane.showInputDialog(
                        this,
                        "Ingrese el ID: "
                );

                try {
                    int id = Integer.parseInt(entrada);

                    biblioteca.prestarMaterial(id);

                    JOptionPane.showMessageDialog(
                            this,
                            "Prestamo realizado"
                    );
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(
                            this,
                            ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            });
        }
    }


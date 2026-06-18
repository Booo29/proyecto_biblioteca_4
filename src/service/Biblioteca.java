package service;

import exceptions.MaterialNoDisponibleException;
import exceptions.MaterialNoEncontradoException;

import model.MaterialBiblioteca;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<MaterialBiblioteca> materiales;

    public Biblioteca() {
        materiales = new ArrayList<>();
    }

    public void agregarMaterial(MaterialBiblioteca material) {
        materiales.add(material);
    }

    //Busqueda por ID
    public MaterialBiblioteca buscarMaterial(int id) throws MaterialNoEncontradoException {
        for(MaterialBiblioteca material : materiales) {
            if (material.getId() == id) {
                return material;
            }
        }

        throw new MaterialNoEncontradoException(
                "No existe un material con el id " + id
        );
    }

    //Hacer funcion para los prestamos

    public void prestarMaterial(int id) throws MaterialNoDisponibleException, MaterialNoEncontradoException{
        MaterialBiblioteca material = buscarMaterial(id);

        if(!material.isDisponible()) {
            throw new MaterialNoDisponibleException(
                    "El material ya se prestó"
            );
        }

        material.prestar();
    }

    public ArrayList<MaterialBiblioteca> obtenerMateriales(){
        return materiales;
    }

}

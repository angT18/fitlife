package com.example.FitLife.repository;

import com.example.FitLife.model.rutina;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class rutinaRepository {

    private List<rutina> listaRutinas = new ArrayList<>();


    public List<rutina> obtenerRutinas() {
        return listaRutinas;
    }

    public rutina buscarPorId(int id) {
        for(rutina rutina : listaRutinas) {
            if (rutina.getId() == id) {
                return rutina;
            }
        }
        return null;
    }

    public rutina guardar(rutina rut) {
        listaRutinas.add(rut);
        return rut;
    }

    public rutina actualizar(rutina rut) {
        int idPosicion = -1;

        for (int i = 0; i < listaRutinas.size(); i++) {
            if (listaRutinas.get(i).getId() == rut.getId()) {
                idPosicion = i;
            }
        }

        if (idPosicion != -1) {
            listaRutinas.set(idPosicion, rut);
            return rut;
        }
        return null;
    }

    public void eliminar(int id) {
        listaRutinas.removeIf(x -> x.getId() == id);
    }

    public List<rutina> buscarPorDificultad(String dificultad) {
        List<rutina> rutinasFiltradas = new ArrayList<>();
        for (rutina rutina : listaRutinas) {
            if (rutina.getDificultad().equalsIgnoreCase(dificultad)) {
                rutinasFiltradas.add(rutina);
            }
        }
        return rutinasFiltradas;
    }

    public List<rutina> 
}
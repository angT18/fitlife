package com.example.FitLife.service;

import com.example.FitLife.model.rutina;
import com.example.FitLife.repository.rutinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class rutinaService {

    @Autowired
    private rutinaRepository rutinaRepository;

    public List<rutina> obtenerRutinas() {
        return rutinaRepository.obtenerRutinas();
    }

    public rutina guardarRutina(rutina rutina) {
        return rutinaRepository.guardar(rutina);
    }

    public rutina updateRutina(rutina rutina) {
        return rutinaRepository.actualizar(rutina);
    }

    public String deleteRutina(int id) {
        rutinaRepository.eliminar(id);
        return "Rutina eliminada";
    }

}

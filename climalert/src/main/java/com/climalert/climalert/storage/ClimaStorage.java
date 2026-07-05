package com.climalert.climalert.storage;

import com.climalert.climalert.model.Clima;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.ArrayList;

@Component
public class ClimaStorage {

    private final List<Clima> historialClima = new ArrayList<>();

    public void guardarClima(Clima clima) {
        historialClima.add(clima);
    }

    public Clima obtenerUltimoClima() {
        if (historialClima.isEmpty()) {
            return null;
        }
        return historialClima.get(historialClima.size() - 1);
    }

    public List<Clima> obtenerHistorialCompleto() {
        return historialClima;
    }
}



package services;

import entities.Temperatura;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;

@ApplicationScoped
public class TemperaturaService {

    private List<Temperatura> lista = new ArrayList<>();

    public void addTemperatura(Temperatura temperatura) {
        lista.add(temperatura);
    }

    public List<Temperatura> obtenerTemperaturas() {
        return Collections.unmodifiableList(lista);
    }

    public OptionalInt maxima() {
        return lista.stream().mapToInt(Temperatura::getMaxima).max();
    }

}

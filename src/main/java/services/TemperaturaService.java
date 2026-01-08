package services;

import entities.Temperatura;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.*;

@ApplicationScoped
public class TemperaturaService implements ITemperaturaService {

    private List<Temperatura> lista = new ArrayList<>();

    public void addTemperatura(Temperatura temperatura) {
        lista.add(temperatura);
    }

    public List<Temperatura> obtenerTemperaturas() {
        return Collections.unmodifiableList(lista);
    }

    public int maxima() {
        return lista.stream().mapToInt(Temperatura::getMaxima).max().getAsInt();
    }

    @Override
    public boolean isEmpty() {
        return lista.isEmpty();
    }

}

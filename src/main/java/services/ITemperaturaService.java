package services;

import java.util.List;

import entities.Temperatura;

public interface ITemperaturaService {
    void addTemperatura(Temperatura temperatura);
    List<Temperatura> obtenerTemperaturas();
    boolean isEmpty();
    int maxima();
}

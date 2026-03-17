package main;

import arraylist.Frecuencia;
import java.util.ArrayList;
import java.util.Map;

public class MainPunto8 {
    public static void main(String[] args) {

        Frecuencia service = new Frecuencia();

        // Genera 100 números aleatorios entre 1 y 20
        ArrayList<Integer> numeros = service.generarNumeros(100, 1, 20);

        service.imprimirLista(numeros, "Lista de 100 números aleatorios:");

        // recorre la lista para determinar cuántas veces aparece cada número
        Map<Integer, Integer> frecuencia = service.calcularFrecuencia(numeros);

        // Construir la tabla que muestre cada número y su frecuencia
        service.imprimirTablaFrecuencia(frecuencia);

        // Identifica cuál es el número que se repite con mayor frecuencia
        int masRepetido = service.numeroMasRepetido(frecuencia);
        System.out.println("Número que se repite con mayor frecuencia: " + masRepetido);
    }
}
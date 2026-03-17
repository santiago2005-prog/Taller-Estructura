package main;

import arreglos.ArregloMinMax;

public class MainPunto4 {
    public static void main(String[] args) {

        ArregloMinMax service = new ArregloMinMax();

        int n = 25;
        int minValor = -50;
        int maxValor = 50;

        int[] numeros = service.generarAleatorios(n, minValor, maxValor);
        int min = service.encontrarMinimo(numeros);
        int max = service.encontrarMaximo(numeros);

        service.imprimirArreglo(numeros, "Números aleatorios:");
        service.imprimirMinMax(min, max);
    }
}
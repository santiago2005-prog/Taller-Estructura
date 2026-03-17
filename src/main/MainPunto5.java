package main;

import arreglos.ArregloInvertido;

public class MainPunto5 {
    public static void main(String[] args) {

        ArregloInvertido service = new ArregloInvertido();

        int n = 20;
        int minValor = -999;
        int maxValor = 999;

        int[] numeros = service.generarAleatorios(n, minValor, maxValor);
        int[] invertidos = service.invertirNumeros(numeros);

        service.imprimirArreglo(numeros, "Números aleatorios:");
        service.imprimirArreglo(invertidos, "Números invertidos:");
    }
}
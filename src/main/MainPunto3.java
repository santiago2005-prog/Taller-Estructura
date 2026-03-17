package main;

import arreglos.ArregloFactorial;

public class MainPunto3 {
    public static void main(String[] args) {

        ArregloFactorial service = new ArregloFactorial();

        int n = 10;   
        int maxValor = 10; 

        int[] numeros = service.generarAleatorios(n, maxValor);
        long[] factoriales = service.calcularFactoriales(numeros);

        service.imprimirArreglo(numeros, "Números aleatorios:");
        service.imprimirArreglo(factoriales, "Factoriales:");
    }
}
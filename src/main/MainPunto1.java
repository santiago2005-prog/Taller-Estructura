package main;

import arreglos.ArregloPrimos;

public class MainPunto1 {

    public static void main(String[] args) {

        ArregloPrimos servicio = new ArregloPrimos();

        int[] primos = servicio.obtenerPrimerosPrimos();
        servicio.imprimirArreglo(primos);
    }
}
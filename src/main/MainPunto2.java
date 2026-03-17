package main;

import arreglos.ArregloPares;

public class MainPunto2 {
    public static void main(String[] args) {

        ArregloPares paresService = new ArregloPares();
        int[] numerosPares = paresService.generar();

        paresService.imprimirLineaUnica(numerosPares);
        System.out.println();

        paresService.imprimirLineasNumeradas(numerosPares);
    }
}
package main;

import arraylist.ListaAleatoria;
import java.util.ArrayList;

public class MainPunto6 {
    public static void main(String[] args) {

        ListaAleatoria service = new ListaAleatoria();

        int minValor = -10;
        int maxValor = 10;

        ArrayList<Integer> numeros = service.generarHastaDiez(minValor, maxValor);

        service.imprimirLista(numeros, "Números aleatorios leídos:");
        int suma = service.calcularSuma(numeros);
        double media = service.calcularMedia(numeros);

        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
    }
}
package main;

import arraylist.OrdenSeparacion;
import java.util.ArrayList;

public class MainPunto9 {
    public static void main(String[] args) {

        OrdenSeparacion service = new OrdenSeparacion();

        ArrayList<Integer> numeros = service.generarNumeros(20, 1, 100);
        service.imprimirLista(numeros, "Lista original:");

        // Ordena la lista de menor a mayor
        ArrayList<Integer> ascendente = service.ordenarAscendente(numeros);
        service.imprimirLista(ascendente, "Lista ordenada ascendente:");

        // Ordena la lista de mayor a menor
        ArrayList<Integer> descendente = service.ordenarDescendente(numeros);
        service.imprimirLista(descendente, "Lista ordenada descendente:");

        // Separa la lista en números pares e impares
        ArrayList<Integer> pares = service.obtenerPares(numeros);
        service.imprimirLista(pares, "Lista de números pares:");

        ArrayList<Integer> impares = service.obtenerImpares(numeros);
        service.imprimirLista(impares, "Lista de números impares:");
    }
}
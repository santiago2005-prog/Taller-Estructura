package main;

import arraylist.ParesArrayList;
import java.util.ArrayList;
import java.util.Scanner;

public class MainPunto7 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ParesArrayList service = new ParesArrayList();

        ArrayList<Integer> pares = service.generarPares(20);
        service.imprimirLista(pares, "ArrayList inicial de 20 números pares:");

        System.out.print("Ingrese un número a insertar en orden: ");
        int valorInsertar = scanner.nextInt();
        service.insertarOrdenado(pares, valorInsertar);
        service.imprimirLista(pares, "ArrayList después de insertar el valor:");

        System.out.print("Ingrese un número a eliminar: ");
        int valorEliminar = scanner.nextInt();
        service.eliminarValor(pares, valorEliminar);
        service.imprimirLista(pares, "ArrayList después de eliminar el valor:");

        scanner.close();
    }
}
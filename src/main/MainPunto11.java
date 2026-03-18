package main;

import matrices.MatrizBusqueda;
import java.util.Scanner;

public class MainPunto11 {
    public static void main(String[] args) {

        MatrizBusqueda service = new MatrizBusqueda();
        Scanner sc = new Scanner(System.in);

        int m = 5; 
        int n = 6; 
        int minValor = 1;
        int maxValor = 50;

        // Generar matriz
        int[][] matriz = service.generarMatriz(m, n, minValor, maxValor);

        // Imprimir matriz
        System.out.println("Matriz generada:");
        service.imprimirMatriz(matriz);

        System.out.print("Ingrese un número a buscar: ");
        int numero = sc.nextInt();

        // Busca número en la matriz
        int[] posicion = service.buscarNumero(matriz, numero);

        if (posicion != null) {
            System.out.println("Número encontrado en fila " + posicion[0] + " columna " + posicion[1]);
        } else {
            System.out.println("Número no encontrado en la matriz.");
        }
    }
}
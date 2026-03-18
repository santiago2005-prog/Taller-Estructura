package main;

import matrices.MatrizSimetrica;
import java.util.Scanner;

public class MainPunto13 {
    public static void main(String[] args) {

        MatrizSimetrica service = new MatrizSimetrica();
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de la matriz (n x n): ");
        int n = sc.nextInt();

        int minValor = -50;
        int maxValor = 50;

        int[][] matriz = service.generarMatriz(n, minValor, maxValor);

        System.out.println("Matriz generada:");
        service.imprimirMatriz(matriz);

        // Determina si es simétrica
        boolean simetrica = service.esSimetrica(matriz);
        System.out.println("¿La matriz es simétrica? " + (simetrica ? "Sí" : "No"));

        // Imprime las esquinas
        service.imprimirEsquinas(matriz);
    }
}
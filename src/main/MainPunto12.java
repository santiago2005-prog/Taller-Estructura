package main;

import matrices.MatrizDiagonal;
import java.util.Scanner;

public class MainPunto12 {
    public static void main(String[] args) {

        MatrizDiagonal service = new MatrizDiagonal();
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de la matriz (n x n): ");
        int n = sc.nextInt();

        int minValor = -50;
        int maxValor = 50;

        // Generar matriz
        int[][] matriz = service.generarMatriz(n, minValor, maxValor);
        
        System.out.println("Matriz generada:");
        service.imprimirMatriz(matriz);

        // Calcular suma de la diagonal opuesta a la principal
        int sumaDiagonalOpuesta = service.sumarDiagonalOpuesta(matriz);
        System.out.println("Sumatoria de la diagonal opuesta a la principal: " + sumaDiagonalOpuesta);
    }
}
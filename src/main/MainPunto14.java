package main;

import matrices.MatrizTranspuesta;

public class MainPunto14 {
    public static void main(String[] args) {

        MatrizTranspuesta service = new MatrizTranspuesta();

        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Imprimir matriz original
        service.imprimirMatriz(matriz, "Matriz original:");

        // Calcular y mostrar transpuesta
        int[][] transpuesta = service.calcularTranspuesta(matriz);
        service.imprimirMatriz(transpuesta, "Matriz transpuesta:");
    }
}
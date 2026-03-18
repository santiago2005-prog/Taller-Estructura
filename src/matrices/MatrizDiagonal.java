package matrices;

import java.util.Random;

public class MatrizDiagonal {

    private Random random = new Random();

    // Genera una matriz n x n con números aleatorios entre minValor y maxValor
    public int[][] generarMatriz(int n, int minValor, int maxValor) {
        int[][] matriz = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = random.nextInt(maxValor - minValor + 1) + minValor;
            }
        }
        return matriz;
    }
    
    public void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }

    // Calcula la sumatoria de la diagonal opuesta a la principal
    public int sumarDiagonalOpuesta(int[][] matriz) {
        int suma = 0;
        int n = matriz.length;
        for (int i = 0; i < n; i++) {
            suma += matriz[i][n - 1 - i];
        }
        return suma;
    }
}
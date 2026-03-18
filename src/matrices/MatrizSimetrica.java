package matrices;

import java.util.Random;

public class MatrizSimetrica {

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

    // Determina si la matriz es simétrica
    public boolean esSimetrica(int[][] matriz) {
        int n = matriz.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) return false;
            }
        }
        return true;
    }

    // Imprime los números de las cuatro esquinas
    public void imprimirEsquinas(int[][] matriz) {
        int n = matriz.length;
        System.out.println("Esquinas de la matriz:");
        System.out.println("Superior izquierda: " + matriz[0][0]);
        System.out.println("Superior derecha: " + matriz[0][n-1]);
        System.out.println("Inferior izquierda: " + matriz[n-1][0]);
        System.out.println("Inferior derecha: " + matriz[n-1][n-1]);
    }
}
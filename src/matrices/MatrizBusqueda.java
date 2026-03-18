package matrices;

import java.util.Random;

public class MatrizBusqueda {

    private Random random = new Random();

    // Genera una matriz de m filas por n columnas con números aleatorios entre minValor y maxValor
    public int[][] generarMatriz(int m, int n, int minValor, int maxValor) {
        int[][] matriz = new int[m][n];
        for (int i = 0; i < m; i++) {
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

    // Busca un número en la matriz y devuelve su posición 
    public int[] buscarNumero(int[][] matriz, int numero) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (matriz[i][j] == numero) {
                    return new int[]{i, j}; 
                }
            }
        }
        return null; 
    }
}
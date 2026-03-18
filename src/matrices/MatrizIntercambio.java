package matrices;

import java.util.Random;

public class MatrizIntercambio {

    private Random random = new Random();

    // Genera una matriz m x n con números aleatorios entre minValor y maxValor
    public int[][] generarMatriz(int m, int n, int minValor, int maxValor) {
        int[][] matriz = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = random.nextInt(maxValor - minValor + 1) + minValor;
            }
        }
        return matriz;
    }

    // Imprime la matriz con un título
    public void imprimirMatriz(int[][] matriz, String titulo) {
        System.out.println(titulo);
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }

    // Intercambia la primera fila con la segunda
    public void intercambiarPrimerasFilas(int[][] matriz) {
        if (matriz.length < 2) return; // si hay menos de 2 filas, no hace nada
        int[] temp = matriz[0];
        matriz[0] = matriz[1];
        matriz[1] = temp;
    }
}
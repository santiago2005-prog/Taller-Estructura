package matrices;

public class MatrizTranspuesta {

    // Imprime una matriz
    public void imprimirMatriz(int[][] matriz, String titulo) {
        System.out.println(titulo);
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }

    // Calcula la transpuesta de la matriz
    public int[][] calcularTranspuesta(int[][] matriz) {
        int m = matriz.length;
        int n = matriz[0].length;
        int[][] transpuesta = new int[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                transpuesta[j][i] = matriz[i][j];
            }
        }
        return transpuesta;
    }
}
package main;

import matrices.MatrizIntercambio;
import java.util.Scanner;

public class MainPunto15 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MatrizIntercambio service = new MatrizIntercambio();

        System.out.print("Ingrese el número de filas (m): ");
        int m = sc.nextInt();
        System.out.print("Ingrese el número de columnas (n): ");
        int n = sc.nextInt();

        int minValor = 1;
        int maxValor = 50;

        // Generar matriz aleatoria
        int[][] matriz = service.generarMatriz(m, n, minValor, maxValor);

        // Imprimir matriz original
        service.imprimirMatriz(matriz, "Matriz original:");

        // Intercambiar la primera fila con la segunda
        service.intercambiarPrimerasFilas(matriz);

        // Imprimir matriz después del intercambio
        service.imprimirMatriz(matriz, "Matriz después de intercambiar la primera y segunda fila:");
    }
}
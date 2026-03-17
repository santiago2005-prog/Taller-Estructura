package arreglos;

import java.util.Random;

public class ArregloMinMax {

    private Random random = new Random();

    public int[] generarAleatorios(int n, int minValor, int maxValor) {
        int[] numeros = new int[n];
        for (int i = 0; i < n; i++) {
            numeros[i] = random.nextInt(maxValor - minValor + 1) + minValor;
        }
        return numeros;
    }

    public int encontrarMinimo(int[] arreglo) {
        int min = arreglo[0];
        for (int num : arreglo) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public int encontrarMaximo(int[] arreglo) {
        int max = arreglo[0];
        for (int num : arreglo) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    public void imprimirArreglo(int[] arreglo, String titulo) {
        System.out.println(titulo);
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public void imprimirMinMax(int min, int max) {
        System.out.println("Número mínimo: " + min);
        System.out.println("Número máximo: " + max);
    }
}
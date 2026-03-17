package arreglos;

import java.util.Random;

public class ArregloFactorial {

    private Random random = new Random();

    public int[] generarAleatorios(int n, int maxValor) {
        int[] numeros = new int[n];
        for (int i = 0; i < n; i++) {
            numeros[i] = random.nextInt(maxValor) + 1;
        }
        return numeros;
    }

    public long[] calcularFactoriales(int[] numeros) {
        long[] factoriales = new long[numeros.length];
        for (int i = 0; i < numeros.length; i++) {
            factoriales[i] = factorial(numeros[i]);
        }
        return factoriales;
    }

    private long factorial(int n) {
        long resultado = 1;
        for (int i = 2; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }

    public void imprimirArreglo(int[] arreglo, String titulo) {
        System.out.println(titulo);
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public void imprimirArreglo(long[] arreglo, String titulo) {
        System.out.println(titulo);
        for (long num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
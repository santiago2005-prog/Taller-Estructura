package arreglos;

import java.util.Random;

public class ArregloInvertido {

    private Random random = new Random();

    public int[] generarAleatorios(int n, int minValor, int maxValor) {
        int[] numeros = new int[n];
        for (int i = 0; i < n; i++) {
            numeros[i] = random.nextInt(maxValor - minValor + 1) + minValor;
        }
        return numeros;
    }

    public int[] invertirNumeros(int[] arreglo) {
        int[] invertidos = new int[arreglo.length];
        for (int i = 0; i < arreglo.length; i++) {
            invertidos[i] = invertirNumero(arreglo[i]);
        }
        return invertidos;
    }

    private int invertirNumero(int n) {
        int resultado = 0;
        int signo = n < 0 ? -1 : 1;
        n = Math.abs(n);
        while (n != 0) {
            resultado = resultado * 10 + n % 10;
            n /= 10;
        }
        return resultado * signo;
    }

    public void imprimirArreglo(int[] arreglo, String titulo) {
        System.out.println(titulo);
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
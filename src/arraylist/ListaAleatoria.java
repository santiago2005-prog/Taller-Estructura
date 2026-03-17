package arraylist;

import java.util.ArrayList;
import java.util.Random;

public class ListaAleatoria {

    private Random random = new Random();

    public ArrayList<Integer> generarHastaDiez(int minValor, int maxValor) {
        ArrayList<Integer> numeros = new ArrayList<>();
        int num = random.nextInt(maxValor - minValor + 1) + minValor;
        while (num != 10) {
            numeros.add(num);
            num = random.nextInt(maxValor - minValor + 1) + minValor;
        }
        numeros.add(10); 
        return numeros;
    }

    public int calcularSuma(ArrayList<Integer> lista) {
        int suma = 0;
        for (int num : lista) {
            suma += num;
        }
        return suma;
    }

    public double calcularMedia(ArrayList<Integer> lista) {
        if (lista.isEmpty()) return 0;
        return (double) calcularSuma(lista) / lista.size();
    }

    public void imprimirLista(ArrayList<Integer> lista, String titulo) {
        System.out.println(titulo);
        for (int num : lista) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

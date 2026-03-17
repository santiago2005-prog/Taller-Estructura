package arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class OrdenSeparacion {

    private Random random = new Random();

    public ArrayList<Integer> generarNumeros(int n, int minValor, int maxValor) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            lista.add(random.nextInt(maxValor - minValor + 1) + minValor);
        }
        return lista;
    }

    // Ordena los elementos de la lista de menor a mayor
    public ArrayList<Integer> ordenarAscendente(ArrayList<Integer> lista) {
        ArrayList<Integer> copia = new ArrayList<>(lista);
        Collections.sort(copia);
        return copia;
    }

    // Ordena los elementos de la lista de mayor a menor
    public ArrayList<Integer> ordenarDescendente(ArrayList<Integer> lista) {
        ArrayList<Integer> copia = new ArrayList<>(lista);
        Collections.sort(copia, Collections.reverseOrder());
        return copia;
    }

    // Separa los números pares en una nueva lista
    public ArrayList<Integer> obtenerPares(ArrayList<Integer> lista) {
        ArrayList<Integer> pares = new ArrayList<>();
        for (int num : lista) {
            if (num % 2 == 0) pares.add(num);
        }
        return pares;
    }

    // Separa los números impares en una nueva lista
    public ArrayList<Integer> obtenerImpares(ArrayList<Integer> lista) {
        ArrayList<Integer> impares = new ArrayList<>();
        for (int num : lista) {
            if (num % 2 != 0) impares.add(num);
        }
        return impares;
    }

    public void imprimirLista(ArrayList<Integer> lista, String titulo) {
        System.out.println(titulo);
        for (int num : lista) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
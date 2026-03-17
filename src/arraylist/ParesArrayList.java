package arraylist;

import java.util.ArrayList;

public class ParesArrayList {

    public ArrayList<Integer> generarPares(int n) {
        ArrayList<Integer> pares = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            pares.add(i * 2);
        }
        return pares;
    }

    public void insertarOrdenado(ArrayList<Integer> lista, int valor) {
        int pos = 0;
        while (pos < lista.size() && lista.get(pos) < valor) {
            pos++;
        }
        lista.add(pos, valor);
    }

    public void eliminarValor(ArrayList<Integer> lista, int valor) {
        lista.remove(Integer.valueOf(valor));
    }

    public void imprimirLista(ArrayList<Integer> lista, String titulo) {
        System.out.println(titulo);
        for (int num : lista) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
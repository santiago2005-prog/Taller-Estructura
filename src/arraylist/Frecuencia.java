package arraylist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Frecuencia {

    private Random random = new Random();

    // Genera una lista de n números aleatorios entre minValor y maxValor
    public ArrayList<Integer> generarNumeros(int n, int minValor, int maxValor) {
        ArrayList<Integer> lista = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            lista.add(random.nextInt(maxValor - minValor + 1) + minValor);
        }
        return lista;
    }

    // ¿Cómo recorrer la lista para determinar cuántas veces aparece cada número?
    // Usamos un HashMap donde la clave es el número y el valor es la frecuencia
    public Map<Integer, Integer> calcularFrecuencia(ArrayList<Integer> lista) {
        Map<Integer, Integer> frecuencia = new HashMap<>();
        for (int num : lista) {
            frecuencia.put(num, frecuencia.getOrDefault(num, 0) + 1);
        }
        return frecuencia;
    }

    // Construye una tabla mostrando cada número y su frecuencia
    public void imprimirTablaFrecuencia(Map<Integer, Integer> frecuencia) {
        System.out.println("Número\tFrecuencia");
        for (int num = 1; num <= 20; num++) {
            int freq = frecuencia.getOrDefault(num, 0);
            System.out.println(num + "\t" + freq);
        }
    }

    // Identifica cuál es el número que se repite con mayor frecuencia
    public int numeroMasRepetido(Map<Integer, Integer> frecuencia) {
        int maxNum = -1;
        int maxFreq = -1;
        for (Map.Entry<Integer, Integer> entry : frecuencia.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                maxNum = entry.getKey();
            }
        }
        return maxNum;
    }

    public void imprimirLista(ArrayList<Integer> lista, String titulo) {
        System.out.println(titulo);
        for (int num : lista) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
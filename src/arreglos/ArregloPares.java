package arreglos;
public class ArregloPares {

    public int[] generar() {
        int[] pares = new int[100];
        for (int i = 0; i < 100; i++) {
            pares[i] = (i + 1) * 2; 
        }
        return pares;
    }

    public void imprimirLineaUnica(int[] arreglo) {
        System.out.println("100 primeros números pares (una sola línea):");
        for (int num : arreglo) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public void imprimirLineasNumeradas(int[] arreglo) {
        System.out.println("100 primeros números pares (10 líneas):");
        for (int i = 0; i < 10; i++) {
            System.out.print("Línea " + (i + 1) + ": ");
            for (int j = 0; j < 10; j++) {
                System.out.print(arreglo[i * 10 + j] + " ");
            }
            System.out.println();
        }
    }
}
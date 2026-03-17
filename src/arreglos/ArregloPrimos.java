package arreglos;

public class ArregloPrimos {

    public int[] obtenerPrimerosPrimos() {
        return new int[]{2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
    }

    public void imprimirArreglo(int[] arreglo) {
        System.out.println("Primeros 10 números primos:");

        for (int numero : arreglo) {
            System.out.print(numero + " ");
        }
    }
}
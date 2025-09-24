package org.example.busquedas;

/**
 * Clase que implementa el algoritmo de ordenamiento por inserción.
 */
public class OrdenamientoInsercion {
    /**
     * Ordena un arreglo de enteros utilizando el algoritmo de inserción.
     * @param arr Arreglo a ordenar (se modifica en el mismo arreglo)
     */
    public static void ordenar(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int clave = arr[i];
            int j = i - 1;
            // Desplaza los elementos mayores que la clave una posición adelante
            while (j >= 0 && arr[j] > clave) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = clave;
        }
    }
}

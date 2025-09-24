package org.example.busquedas;

public class BusquedaBinaria {
    /**
     * Realiza una búsqueda binaria en el arreglo ordenado
     * @param arr Arreglo ordenado donde buscar
     * @param elemento Elemento a buscar
     * @return Objeto con el resultado de la búsqueda y el número de comparaciones
     */
    public static ResultadoBusqueda buscar(int[] arr, int elemento) {
        int izquierda = 0;
        int derecha = arr.length - 1;
        int comparaciones = 0;

        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            comparaciones++;

            if (arr[medio] == elemento) {
                return new ResultadoBusqueda(true, medio, comparaciones);
            }

            if (arr[medio] < elemento) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }

        return new ResultadoBusqueda(false, -1, comparaciones);
    }
}

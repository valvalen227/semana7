package org.example.busquedas;

public class BusquedaLineal {
    /**
     * Realiza una búsqueda lineal en el arreglo
     * @param arr Arreglo donde buscar
     * @param elemento Elemento a buscar
     * @return Objeto con el resultado de la búsqueda y el número de comparaciones
     */
    public static ResultadoBusqueda buscar(int[] arr, int elemento) {
        int comparaciones = 0;

        for (int i = 0; i < arr.length; i++) {
            comparaciones++;
            if (arr[i] == elemento) {
                return new ResultadoBusqueda(true, i, comparaciones);
            }
        }

        return new ResultadoBusqueda(false, -1, comparaciones);
    }
}

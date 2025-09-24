package org.example;

import org.example.busquedas.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

@SpringBootApplication
public class Main implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) {
        // 1. Generar arreglo de 20 números aleatorios
        int[] numeros = generarArregloAleatorio(20, 1, 100);

        // 2. Imprimir arreglo original
        System.out.println("Arreglo original:");
        System.out.println(Arrays.toString(numeros));

        // 3. Ordenar e imprimir arreglo ordenado
        int[] numerosOrdenados = numeros.clone();
        OrdenamientoInsercion.ordenar(numerosOrdenados);
        System.out.println("\nArreglo ordenado:");
        System.out.println(Arrays.toString(numerosOrdenados));

        // 4. Pedir número a buscar
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nIngrese el número a buscar: ");
        int numeroBuscado = scanner.nextInt();

        // 5. Realizar búsquedas
        // Búsqueda Lineal
        ResultadoBusqueda resultadoLineal = BusquedaLineal.buscar(numerosOrdenados, numeroBuscado);
        System.out.println("\nResultados de la búsqueda lineal:");
        mostrarResultados(resultadoLineal);

        // Búsqueda Binaria
        ResultadoBusqueda resultadoBinario = BusquedaBinaria.buscar(numerosOrdenados, numeroBuscado);
        System.out.println("\nResultados de la búsqueda binaria:");
        mostrarResultados(resultadoBinario);

        // 6. Comparar resultados
        System.out.println("\nComparación de métodos:");
        System.out.println("- Búsqueda lineal realizó " + resultadoLineal.getComparaciones() + " comparaciones");
        System.out.println("- Búsqueda binaria realizó " + resultadoBinario.getComparaciones() + " comparaciones");

        scanner.close();
    }

    private static int[] generarArregloAleatorio(int tamano, int min, int max) {
        Random random = new Random();
        int[] arr = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            arr[i] = random.nextInt(max - min + 1) + min;
        }
        return arr;
    }

    private static void mostrarResultados(ResultadoBusqueda resultado) {
        if (resultado.isEncontrado()) {
            System.out.println("Número encontrado en la posición: " + resultado.getPosicion());
        } else {
            System.out.println("Número no encontrado");
        }
        System.out.println("Número de comparaciones realizadas: " + resultado.getComparaciones());
    }
}

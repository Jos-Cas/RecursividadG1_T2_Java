/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursividad;

import java.util.Scanner;

/**
 *
 * @author joshu
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("\n===== RECURSIVIDAD (Java) =====");
            System.out.println("1) Contar vocales de una cadena");
            System.out.println("2) Entero con mayor suma de dígitos");
            System.out.println("3) Suma de los primeros n positivos S(n)");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            opcion = leerEntero(sc);

            switch (opcion) {
                case 1 -> ejercicio1(sc);
                case 2 -> ejercicio2(sc);
                case 3 -> ejercicio3(sc);
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void ejercicio1(Scanner sc) {
        System.out.print("Escribe una cadena: ");
        String texto = sc.nextLine();
        System.out.println("Número de vocales: " + Ejercicios.vocales(texto));
    }

    private static void ejercicio2(Scanner sc) {
        System.out.println("Escribe enteros positivos (uno por línea). Termina con 0 o un negativo.");
        int mejor = -1, mejorSuma = -1;
        boolean hayDatos = false;
        while (true) {
            System.out.print("Entero: ");
            int n = leerEntero(sc);
            if (n <= 0) break;
            int suma = Ejercicios.sumaDigitos(n);
            System.out.println("  Suma de dígitos de " + n + " = " + suma);
            if (suma > mejorSuma) {
                mejorSuma = suma;
                mejor = n;
            }
            hayDatos = true;
        }
        if (hayDatos) {
            System.out.println("El entero con mayor suma de dígitos es " + mejor
                    + " (suma = " + mejorSuma + ")");
        } else {
            System.out.println("No se ingresaron números.");
        }
    }

    private static void ejercicio3(Scanner sc) {
        System.out.print("Valor de n: ");
        int n = leerEntero(sc);
        if (n < 0) {
            System.out.println("n debe ser positivo.");
            return;
        }
        System.out.println("S(" + n + ") = " + Ejercicios.sumaN(n));
    }

    private static int leerEntero(Scanner sc) {
        while (true) {
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.print("Escribe un número entero válido: ");
            }
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recursividad;

/**
 * Métodos recursivos de la práctica "4. Ejercicios".
 *
 * @author joshu
 */
public class Ejercicios {

    // ---------- Ejercicio 1 ----------
    /** Cuenta las vocales de una cadena (recursivo). */
    public static int vocales(String s) {
        return vocales(s, 0);
    }

    private static int vocales(String s, int i) {
        if (i >= s.length()) {            // caso base: se acabó la cadena
            return 0;
        }
        int esVocal = esVocal(s.charAt(i)) ? 1 : 0;
        return esVocal + vocales(s, i + 1);   // caso recursivo
    }

    private static boolean esVocal(char c) {
        return "aeiouáéíóúüAEIOUÁÉÍÓÚÜ".indexOf(c) >= 0;
    }

    // ---------- Ejercicio 2 ----------
    /** Suma de los dígitos de un entero positivo (recursivo). */
    public static int sumaDigitos(int n) {
        if (n < 10) {                     // caso base: un solo dígito
            return n;
        }
        return (n % 10) + sumaDigitos(n / 10);   // último dígito + resto
    }

    // ---------- Ejercicio 3 ----------
    /** S(n) = S(n-1) + n, con S(0) = 0 (recursivo). */
    public static long sumaN(int n) {
        if (n <= 0) {                     // caso base
            return 0;
        }
        return sumaN(n - 1) + n;          // caso recursivo
    }
}

/**
 * EJERCICIO 02 — Tabla de multiplicar interactiva
 * Nivel: Básico-Intermedio
 *
 * INSTRUCCIONES:
 * Genera una tabla de multiplicar del 1 al 10 para un número dado.
 * Luego amplía el programa para generar tablas del 1 al N usando
 * bucles anidados.
 *
 * PARTE A: Tabla del número 6 (del 1 al 12)
 * PARTE B: Tabla completa del 1 al 5 (usando bucles anidados)
 * PARTE C: Pirámide de números
 *
 * SALIDA ESPERADA — PARTE A:
 *   === TABLA DEL 6 ===
 *   6 x  1 =  6
 *   6 x  2 = 12
 *   ...
 *   6 x 12 = 72
 *
 * SALIDA ESPERADA — PARTE B:
 *        1    2    3    4    5
 *    1   1    2    3    4    5
 *    2   2    4    6    8   10
 *    3   3    6    9   12   15
 *    4   4    8   12   16   20
 *    5   5   10   15   20   25
 *
 * SALIDA ESPERADA — PARTE C:
 *   1
 *   1 2
 *   1 2 3
 *   1 2 3 4
 *   1 2 3 4 5
 *
 * OBJETIVO: Practicar bucles for simples y anidados con formato de salida.
 */
public class Ejercicio02_TablaMultiplicar {

    public static void main(String[] args) {

        // PARTE A: Tabla de multiplicar de un número
        int numero = 6;
        int limite = 12;

        System.out.println("=== TABLA DEL " + numero + " ===");

        // TODO 1: Usa un bucle for para imprimir la tabla del 'numero' hasta 'limite'
        // Usa printf para alinear los números: %d x %2d = %2d

        System.out.println();

        // PARTE B: Tabla completa del 1 al N
        int n = 5;
        System.out.println("=== TABLA COMPLETA DEL 1 AL " + n + " ===");

        // TODO 2: Imprime la fila de encabezado (columnas)
        // Pista: System.out.printf("%5s", ""); para el espacio inicial
        //        Luego for para los números de columna

        // TODO 3: Usa bucles anidados para imprimir la tabla
        // El bucle externo maneja las filas, el interno las columnas

        System.out.println();

        // PARTE C: Pirámide de números
        int alturaPiramide = 5;
        System.out.println("=== PIRÁMIDE DE NÚMEROS ===");

        // TODO 4: Usa bucles anidados para generar la pirámide
        // Pista: el bucle externo controla la fila (1 a alturaPiramide)
        //        el bucle interno imprime los números del 1 hasta el número de fila

    }
}

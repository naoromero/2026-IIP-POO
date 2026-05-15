/**
 * EJERCICIO 03 — Precedencia de operadores
 * Nivel: Intermedio
 *
 * INSTRUCCIONES:
 * PARTE A — Sin ejecutar el programa, calcula mentalmente el valor
 * que tendrá cada variable. Escribe tu respuesta en el comentario
 * de cada línea, luego compila y ejecuta para verificar.
 *
 * PARTE B — Reescribe cada expresión usando paréntesis para que
 * quede explícitamente claro el orden de evaluación.
 *
 * OBJETIVO: Comprender la precedencia de operadores y el uso
 * de paréntesis para controlar el orden de evaluación.
 */
public class Ejercicio03_PrecedenciaOperadores {

    public static void main(String[] args) {

        System.out.println("=== PARTE A: PREDICE EL RESULTADO ===");

        // Calcula el valor antes de ejecutar y escribe tu respuesta en el comentario

        int r1 = 2 + 3 * 4;          // Tu respuesta: ???  → Real:
        int r2 = (2 + 3) * 4;        // Tu respuesta: ???  → Real:
        int r3 = 10 - 4 / 2;         // Tu respuesta: ???  → Real:
        int r4 = 10 % 3 + 2;         // Tu respuesta: ???  → Real:
        int r5 = 2 * 3 + 4 * 5;      // Tu respuesta: ???  → Real:

        boolean r6 = 5 > 3 && 2 < 4;         // Tu respuesta: ???  → Real:
        boolean r7 = 5 > 3 || 2 > 4;         // Tu respuesta: ???  → Real:
        boolean r8 = !true || false;          // Tu respuesta: ???  → Real:
        boolean r9 = !(true || false);        // Tu respuesta: ???  → Real:
        boolean r10 = 3 + 2 == 5 && 4 / 2 == 2; // Tu respuesta: ???  → Real:

        System.out.println("r1  = " + r1);
        System.out.println("r2  = " + r2);
        System.out.println("r3  = " + r3);
        System.out.println("r4  = " + r4);
        System.out.println("r5  = " + r5);
        System.out.println("r6  = " + r6);
        System.out.println("r7  = " + r7);
        System.out.println("r8  = " + r8);
        System.out.println("r9  = " + r9);
        System.out.println("r10 = " + r10);

        System.out.println();
        System.out.println("=== PARTE B: CONVERSIONES CON PRECEDENCIA ===");

        // PROBLEMA: El siguiente cálculo de promedio tiene un error de precedencia.
        // Actualmente da 45.0, pero el resultado correcto es 61.67
        // Corrígelo usando paréntesis en el lugar correcto.

        double nota1 = 55, nota2 = 70, nota3 = 60;
        double promedioIncorrecto = nota1 + nota2 + nota3 / 3;   // ← INCORRECTO

        // TODO: escribe la versión corregida
        double promedioCorrecto = nota1 + nota2 + nota3 / 3;  // ← corrige esta línea

        System.out.printf("Promedio incorrecto: %.2f%n", promedioIncorrecto);
        System.out.printf("Promedio correcto:   %.2f%n", promedioCorrecto);

        System.out.println();
        System.out.println("=== PARTE C: DESAFÍO ===");

        // TODO: Escribe una sola expresión (sin if) que sea true solo cuando:
        // - x está entre 10 y 20 (inclusive) Y
        // - x NO es divisible por 3
        int x = 14;
        boolean condicion = false;  // reemplaza false con la expresión correcta

        System.out.println("x = " + x + ", condición = " + condicion);
        // Resultado esperado para x=14: true (está entre 10-20 y no es divisible por 3)
        // Prueba también con x=15: false (está entre 10-20 PERO es divisible por 3)
        // Prueba también con x=25: false (no está entre 10-20)
    }
}

/**
 * EJERCICIO 03 — Números primos y FizzBuzz
 * Nivel: Intermedio-Avanzado
 *
 * INSTRUCCIONES:
 *
 * PARTE A — FizzBuzz Universitario:
 * Para los números del 1 al 30, imprime:
 *   - "Creditos"   si el número es divisible por 3
 *   - "Semestre"   si el número es divisible por 5
 *   - "Graduacion" si el número es divisible por ambos (3 y 5)
 *   - El número mismo si no cumple ninguna condición
 *
 * PARTE B — Detector de números primos:
 * Imprime todos los números primos entre 1 y 50.
 * Un número es primo si solo es divisible entre 1 y sí mismo.
 *
 * PARTE C — Suma de dígitos:
 * Dado el número 12345, calcula la suma de sus dígitos: 1+2+3+4+5 = 15
 * Usa un bucle while y el operador módulo.
 *
 * SALIDA ESPERADA — PARTE A (primeras líneas):
 *   1
 *   2
 *   Creditos
 *   4
 *   Semestre
 *   Creditos
 *   7
 *   8
 *   Creditos
 *   Semestre
 *   11
 *   Creditos
 *   13
 *   14
 *   Graduacion
 *   ...
 *
 * SALIDA ESPERADA — PARTE B:
 *   Primos del 1 al 50: 2 3 5 7 11 13 17 19 23 29 31 37 41 43 47
 *   Total de primos encontrados: 15
 *
 * SALIDA ESPERADA — PARTE C:
 *   Número: 12345
 *   Suma de dígitos: 15
 *
 * PISTA PARA PRIMOS:
 * Para verificar si n es primo, intenta dividirlo entre 2, 3, ..., n-1.
 * Si ninguna división da residuo 0, entonces es primo.
 * Usa una variable boolean 'esPrimo' que empieza en true
 * y se vuelve false si encuentras algún divisor.
 *
 * PISTA PARA SUMA DE DÍGITOS:
 * El último dígito de n se obtiene con: n % 10
 * Para "quitar" el último dígito: n = n / 10
 * Repite mientras n > 0
 *
 * OBJETIVO: Integrar estructuras de control anidadas y múltiples
 * condiciones en un problema de nivel intermedio.
 */
public class Ejercicio03_NumerosPrimos {

    public static void main(String[] args) {

        // PARTE A: FizzBuzz Universitario
        System.out.println("=== PARTE A: FIZZBUZZ UNIVERSITARIO ===");

        // TODO 1: Implementa el FizzBuzz universitario para el 1 al 30
        // PISTA: Verifica primero "Graduacion" (divisible por 3 Y por 5),
        //        luego "Creditos", luego "Semestre", luego el número.
        //        Si verificas en otro orden, obtendrás resultados incorrectos.

        System.out.println();

        // PARTE B: Números primos
        System.out.println("=== PARTE B: NÚMEROS PRIMOS DEL 1 AL 50 ===");
        System.out.print("Primos: ");
        int contadorPrimos = 0;

        // TODO 2: Bucle externo del 2 al 50 (el 1 no es primo)
        for (int numero = 2; numero <= 50; numero++) {

            boolean esPrimo = true;  // asumimos que es primo

            // TODO 3: Bucle interno para verificar divisores del 2 al numero-1
            // Si encuentras que numero % divisor == 0, entonces NO es primo (esPrimo = false)
            // y puedes usar break para salir del bucle interno

            // TODO 4: Si esPrimo sigue siendo true, imprímelo e incrementa el contador

        }
        System.out.println();
        System.out.println("Total de primos encontrados: " + contadorPrimos);

        System.out.println();

        // PARTE C: Suma de dígitos
        System.out.println("=== PARTE C: SUMA DE DÍGITOS ===");
        int numeroOriginal = 12345;
        int numero = numeroOriginal;
        int sumaDigitos = 0;

        // TODO 5: Usa while para extraer y sumar los dígitos
        // Mientras numero > 0:
        //   sumaDigitos += numero % 10;  ← agrega el último dígito
        //   numero /= 10;                ← elimina el último dígito

        System.out.println("Número: " + numeroOriginal);
        System.out.println("Suma de dígitos: " + sumaDigitos);
    }
}

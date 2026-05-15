/**
 * EJERCICIO 02 — Conversiones de tipos
 * Nivel: Intermedio
 *
 * INSTRUCCIONES:
 * Completa los espacios marcados con TODO para realizar conversiones
 * entre tipos de datos. Lee cada comentario cuidadosamente.
 *
 * OBJETIVO: Practicar widening, narrowing y conversión String-número.
 */
public class Ejercicio02_Conversiones {

    public static void main(String[] args) {

        System.out.println("=== PARTE 1: Conversión implícita ===");

        int entero = 500;

        // TODO 1: Convierte 'entero' a double de forma implícita
        double decimal = 0; // reemplaza 0 con la conversión correcta

        // TODO 2: Convierte 'entero' a long de forma implícita
        long grande = 0;    // reemplaza 0 con la conversión correcta

        System.out.println("int original:   " + entero);
        System.out.println("→ double:       " + decimal);
        System.out.println("→ long:         " + grande);

        System.out.println();
        System.out.println("=== PARTE 2: Conversión explícita ===");

        double precio = 199.99;

        // TODO 3: Convierte 'precio' a int usando casting explícito
        int precioEntero = 0;  // reemplaza 0 con la conversión correcta

        System.out.printf("double original: %.2f%n", precio);
        System.out.println("→ int (cast):    " + precioEntero);

        System.out.println();
        System.out.println("=== PARTE 3: String ↔ número ===");

        String strNota = "87";
        String strPeso = "68.5";

        // TODO 4: Parsea strNota a int
        int nota = 0;    // reemplaza 0 con Integer.parseInt(...)

        // TODO 5: Parsea strPeso a double
        double peso = 0; // reemplaza 0 con Double.parseDouble(...)

        System.out.println("String \"" + strNota + "\" → int: " + nota);
        System.out.printf("String \"%s\" → double: %.1f%n", strPeso, peso);

        // TODO 6: Convierte el int 'nota' de vuelta a String
        String notaTexto = ""; // usa String.valueOf(nota)

        System.out.println("int " + nota + " → String: \"" + notaTexto + "\"");

        System.out.println();
        System.out.println("=== PARTE 4: Cálculo con casting ===");

        // PROBLEMA: calcula el promedio de 3 notas enteras como decimal
        int nota1 = 75, nota2 = 88, nota3 = 92;

        // TODO 7: Calcula el promedio como double.
        // PISTA: sin casting la división entre enteros da un entero
        // (75 + 88 + 92) / 3 = 85 (entero, no decimal)
        // Usa casting en el numerador para obtener el resultado correcto
        double promedio = (nota1 + nota2 + nota3) / 3;  // ← ESTO ESTÁ MAL, corrígelo

        System.out.printf("Promedio de %d, %d, %d = %.2f%n", nota1, nota2, nota3, promedio);
    }
}

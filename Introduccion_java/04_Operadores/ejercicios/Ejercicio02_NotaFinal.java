/**
 * EJERCICIO 02 — Cálculo de nota final con condiciones
 * Nivel: Intermedio
 *
 * INSTRUCCIONES:
 * Dado el sistema de evaluación de una clase universitaria:
 *   - Examen parcial 1:  25%
 *   - Examen parcial 2:  25%
 *   - Proyecto:          30%
 *   - Participación:     20%
 *
 * Calcula la nota final del estudiante y determina su estado usando
 * operadores lógicos y el operador ternario.
 *
 * DATOS DE ENTRADA (cambia los valores para probar):
 *   parcial1     = 78.0
 *   parcial2     = 85.0
 *   proyecto     = 91.0
 *   participacion = 88.0
 *
 * SALIDA ESPERADA:
 *   === CÁLCULO DE NOTA FINAL ===
 *   Parcial 1 (25%):      78.00 → aporte: 19.50
 *   Parcial 2 (25%):      85.00 → aporte: 21.25
 *   Proyecto  (30%):      91.00 → aporte: 27.30
 *   Participación (20%):  88.00 → aporte: 17.60
 *   ----------------------------------
 *   Nota final:           85.65
 *   Estado:               Aprobado
 *   ¿Distinción? (≥90):   false
 *   ¿Necesita recuperación? (60-69): false
 *
 * PISTA:
 * - La nota de aporte de cada componente = nota * porcentaje / 100
 * - Aprobado si nota >= 60
 * - Usa el operador ternario para determinar "Aprobado" / "Reprobado"
 * - Usa operadores lógicos para las condiciones adicionales
 *
 * OBJETIVO: Aplicar operadores aritméticos, relacionales y lógicos
 * en un problema de cálculo académico.
 */
public class Ejercicio02_NotaFinal {

    public static void main(String[] args) {

        // Datos de entrada
        double parcial1      = 78.0;
        double parcial2      = 85.0;
        double proyecto      = 91.0;
        double participacion = 88.0;

        // TODO 1: Calcula el aporte ponderado de cada componente
        // aporteParcial1 = parcial1 * 25 / 100
        double aporteParcial1 = 0;  // reemplaza con la fórmula
        double aporteParcial2 = 0;
        double aporteProyecto = 0;
        double aporteParticipacion = 0;

        // TODO 2: Calcula la nota final (suma de los aportes)
        double notaFinal = 0;

        // TODO 3: Imprime cada componente con su aporte
        System.out.println("=== CÁLCULO DE NOTA FINAL ===");
        // System.out.printf("Parcial 1 (25%%):     %.2f → aporte: %.2f%n", parcial1, aporteParcial1);
        // ... imprime los demás

        System.out.println("----------------------------------");

        // TODO 4: Imprime la nota final con 2 decimales
        // System.out.printf("Nota final:          %.2f%n", notaFinal);

        // TODO 5: Usa el operador ternario para determinar el estado
        // String estado = (notaFinal >= 60) ? "Aprobado" : "Reprobado";
        // System.out.println("Estado:              " + estado);

        // TODO 6: Imprime si tiene distinción (nota >= 90)
        // boolean tieneDistincion = notaFinal >= 90;
        // System.out.println("¿Distinción? (≥90):  " + tieneDistincion);

        // TODO 7: Imprime si necesita recuperación (60 <= nota < 70)
        // boolean necesitaRecuperacion = notaFinal >= 60 && notaFinal < 70;
        // System.out.println("¿Necesita recuperación? (60-69): " + necesitaRecuperacion);
    }
}

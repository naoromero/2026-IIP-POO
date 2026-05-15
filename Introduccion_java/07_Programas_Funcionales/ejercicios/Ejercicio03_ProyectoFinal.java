import java.util.Scanner;

/**
 * EJERCICIO 03 — PROYECTO FINAL DEL CURSO
 * Nivel: Avanzado (integrador)
 *
 * =========================================================
 *             SISTEMA DE MATRÍCULA SIMPLIFICADO
 * =========================================================
 *
 * DESCRIPCIÓN:
 * Implementa un sistema de matrícula universitaria simplificado
 * que permita al usuario ingresar datos de un estudiante, verificar
 * si cumple los requisitos para matricularse, calcular costos y
 * generar un comprobante de matrícula.
 *
 * REGLAS DEL SISTEMA:
 *
 * REQUISITOS PARA MATRICULARSE:
 *   - Índice académico >= 60.0
 *   - Sin deuda pendiente (el usuario responde s/n)
 *   - Al menos 1 ciclo de estudio previo (excepto primer ingreso)
 *
 * CÁLCULO DE COSTO DE MATRÍCULA:
 *   - Cada crédito cuesta L. 150.00
 *   - Si el índice >= 90: descuento del 15% (beca)
 *   - Si el índice >= 80: descuento del 10%
 *   - Si el índice < 60:  no puede matricularse (ver requisitos)
 *   - El máximo de créditos por ciclo es 21
 *   - Cargo adicional fijo de L. 200.00 por servicios universitarios
 *
 * FLUJO DEL PROGRAMA:
 * 1. Dar bienvenida y pedir datos del estudiante:
 *    - Nombre completo
 *    - Número de cuenta
 *    - ¿Es primer ingreso? (s/n)
 *    - Índice académico (si no es primer ingreso)
 *    - ¿Tiene deuda pendiente? (s/n)
 *
 * 2. Verificar si cumple los requisitos para matricularse.
 *    Si no cumple, mostrar el motivo y terminar.
 *
 * 3. Si puede matricularse:
 *    - Pedir número de créditos a matricular (1-21)
 *    - Calcular el costo total con descuentos aplicables
 *    - Mostrar el comprobante de matrícula
 *
 * EJEMPLO DE COMPROBANTE:
 *   ╔══════════════════════════════════════════╗
 *   ║     COMPROBANTE DE MATRÍCULA — UNAH     ║
 *   ╠══════════════════════════════════════════╣
 *   ║ Nombre:    Ana María López               ║
 *   ║ N° Cuenta: 20211001234                  ║
 *   ║ Índice:    88.50                         ║
 *   ╠══════════════════════════════════════════╣
 *   ║ Créditos a matricular:    18             ║
 *   ║ Costo por crédito:        L.    150.00   ║
 *   ║ Subtotal:                 L.  2,700.00   ║
 *   ║ Descuento (10%):          L.   -270.00   ║
 *   ║ Servicios universitarios: L.    200.00   ║
 *   ║                           ──────────     ║
 *   ║ TOTAL A PAGAR:            L.  2,630.00   ║
 *   ╚══════════════════════════════════════════╝
 *   Matrícula registrada exitosamente.
 *
 * REQUISITOS TÉCNICOS:
 * 1. Usa Scanner para toda la entrada de datos.
 * 2. Valida TODOS los datos ingresados.
 * 3. Usa constantes (final) para los valores fijos.
 * 4. Usa métodos estáticos para:
 *    - verificarRequisitos(boolean primerIngreso, double indice, boolean tieneDeuda)
 *    - calcularCosto(int creditos, double indice)
 * 5. Documenta el código con Javadoc y comentarios de línea.
 * 6. El programa debe estar completamente funcional y sin errores.
 *
 * OBJETIVO: Demostrar dominio de todos los conceptos del curso
 * en un programa completo, funcional y bien estructurado.
 */
public class Ejercicio03_ProyectoFinal {

    // TODO 1: Declara las constantes necesarias
    // public static final double COSTO_CREDITO = 150.0;
    // public static final double CARGOS_SERVICIOS = 200.0;
    // public static final double DESCUENTO_BECA = 0.15;
    // public static final double DESCUENTO_HONOR = 0.10;
    // public static final double INDICE_MINIMO = 60.0;
    // public static final int MAX_CREDITOS = 21;

    /**
     * TODO 2: Implementa este método.
     * Verifica si el estudiante cumple los requisitos para matricularse.
     *
     * @param primerIngreso true si es primer ingreso, false si no.
     * @param indice        El índice académico del estudiante.
     * @param tieneDeuda    true si tiene deuda pendiente.
     * @return true si puede matricularse, false si no.
     */
    public static boolean verificarRequisitos(boolean primerIngreso, double indice, boolean tieneDeuda) {
        // TODO: implementar la lógica de verificación
        // Si tiene deuda: no puede
        // Si no es primer ingreso y su índice < 60: no puede
        // En cualquier otro caso: sí puede
        return false;  // reemplaza con la lógica correcta
    }

    /**
     * TODO 3: Implementa este método.
     * Calcula el costo total de la matrícula con descuentos.
     *
     * @param creditos El número de créditos a matricular.
     * @param indice   El índice académico del estudiante.
     * @return El costo total a pagar.
     */
    public static double calcularCosto(int creditos, double indice) {
        // TODO: implementar el cálculo
        // subtotal = creditos * COSTO_CREDITO
        // descuento = subtotal * porcentajeDescuento (según índice)
        // total = subtotal - descuento + CARGOS_SERVICIOS
        return 0;  // reemplaza con el cálculo correcto
    }

    /**
     * TODO 4: Implementa el método main con el flujo completo del sistema.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // TODO 5: Implementa el flujo completo según las instrucciones

        sc.close();
    }
}

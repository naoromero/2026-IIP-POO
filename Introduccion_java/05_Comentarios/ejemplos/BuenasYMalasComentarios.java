/**
 * EJEMPLO 01 — Buenas y malas prácticas de comentarios
 *
 * Este archivo muestra los tres tipos de comentarios de Java y
 * ejemplifica las buenas y malas prácticas de documentación de código.
 *
 * @author Curso de Introducción a Java
 * @version 1.0
 */
public class BuenasYMalasComentarios {

    /** Número máximo de intentos permitidos antes de bloquear la cuenta. */
    public static final int MAX_INTENTOS = 3;

    /** Tasa de IVA vigente en Honduras (15%). */
    public static final double TASA_IVA = 0.15;

    /**
     * Punto de entrada del programa. Demuestra el uso correcto e incorrecto
     * de comentarios en Java.
     *
     * @param args argumentos de línea de comandos (no se usan en este ejemplo)
     */
    public static void main(String[] args) {

        // ============================================================
        // SECCIÓN 1: EJEMPLOS DE MAL USO DE COMENTARIOS
        // ============================================================

        // ❌ MAL: el comentario repite lo que el código ya dice claramente
        int edad = 25;  // declara una variable edad con valor 25

        // ❌ MAL: comentario que no agrega información útil
        System.out.println("Hola");  // imprime Hola en la consola

        // ❌ MAL: comentario desactualizado (el código hace - pero el comentario dice +)
        // Suma los valores de precio y descuento
        double total = 100.0 - 15.0;   // alguien cambió + por - sin actualizar


        // ============================================================
        // SECCIÓN 2: EJEMPLOS DE BUEN USO DE COMENTARIOS
        // ============================================================

        // ✅ BIEN: explica el PORQUÉ de una decisión no obvia
        // Restamos 1 porque String.charAt() usa índice base-0
        String texto = "Universidad";
        char ultimaLetra = texto.charAt(texto.length() - 1);

        // ✅ BIEN: documenta una fórmula matemática para que sea comprensible
        // Fórmula de IVA incluido: precioConIVA = precioBase * (1 + tasa)
        double precioBase    = 500.0;
        double precioConIVA  = precioBase * (1 + TASA_IVA);

        // ✅ BIEN: explica una restricción o caso especial
        // El índice académico se representa con una escala de 0.0 a 100.0,
        // aunque en algunas universidades la escala es de 0.0 a 4.0
        double indice = 85.5;

        // ✅ BIEN: comenta código deshabilitado temporalmente con una razón
        // Deshabilitado hasta resolver el bug en el módulo de reportes (issue #47)
        // generarReporte(indice);


        // ============================================================
        // SECCIÓN 3: COMENTARIO DE BLOQUE PARA EXPLICACIÓN LARGA
        // ============================================================

        /*
         * El siguiente cálculo determina si el estudiante es elegible
         * para una beca académica. Los criterios son:
         *   1. Índice académico >= 85.0
         *   2. Sin deudas administrativas (representado por sinDeudas)
         *   3. Estar actualmente matriculado (representado por estaMatriculado)
         *
         * Se usa && (AND) porque TODOS los criterios deben cumplirse.
         */
        boolean sinDeudas       = true;
        boolean estaMatriculado = true;
        boolean elegibleBeca    = (indice >= 85.0) && sinDeudas && estaMatriculado;


        // ============================================================
        // SECCIÓN 4: USO DE TODO Y FIXME
        // ============================================================

        // TODO: agregar validación para que 'edad' no sea negativa
        // TODO: conectar esto con la base de datos de estudiantes

        // FIXME: el cálculo de IVA falla para precios con más de 10 dígitos

        System.out.println("=== Resultados ===");
        System.out.println("Última letra de 'Universidad': " + ultimaLetra);
        System.out.printf("Precio con IVA (L. %.2f): L. %.2f%n", precioBase, precioConIVA);
        System.out.println("Elegible para beca: " + elegibleBeca);
    }
}

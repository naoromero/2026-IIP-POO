/**
 * EJERCICIO 01 — Documenta el código correctamente
 * Nivel: Básico
 *
 * INSTRUCCIONES:
 * El siguiente programa funciona correctamente pero NO tiene comentarios.
 * Tu tarea es agregar comentarios apropiados en los lugares marcados con [COMENTAR].
 *
 * REGLAS:
 * 1. Usa comentario de línea (//) para explicaciones cortas.
 * 2. Usa comentario de bloque (/* *) para la explicación del algoritmo.
 * 3. Agrega Javadoc /** *) en la cabecera del archivo y antes del método main.
 * 4. NO expliques qué hace el código (eso ya se ve), explica el PORQUÉ.
 * 5. Los comentarios deben ser en español.
 *
 * OBJETIVO: Desarrollar el hábito de documentar código de forma útil.
 */

// [COMENTAR]: Agrega aquí el comentario Javadoc de la clase con @author y @version

public class Ejercicio01_DocumentaElCodigo {

    // [COMENTAR]: Documenta esta constante con un comentario de campo Javadoc
    public static final double DESCUENTO_ESTUDIANTE = 0.10;

    // [COMENTAR]: Agrega Javadoc al método main
    public static void main(String[] args) {

        double precioOriginal = 350.0;

        // [COMENTAR]: Explica POR QUÉ se multiplica por (1 - descuento)
        double precioFinal = precioOriginal * (1 - DESCUENTO_ESTUDIANTE);

        // [COMENTAR]: Explica qué significa el resultado del siguiente cálculo
        double ahorro = precioOriginal - precioFinal;

        // [COMENTAR]: Agrega un bloque de comentario antes de este bloque
        // explicando la lógica de clasificación del descuento
        String categoria;
        if (ahorro > 50) {
            categoria = "Descuento alto";
        } else if (ahorro > 20) {
            categoria = "Descuento moderado";
        } else {
            categoria = "Descuento bajo";
        }

        System.out.println("=== FACTURA CON DESCUENTO ESTUDIANTIL ===");
        System.out.printf("Precio original: L. %.2f%n", precioOriginal);
        System.out.printf("Descuento (10%%): L. %.2f%n", ahorro);
        System.out.printf("Precio final:    L. %.2f%n", precioFinal);
        System.out.println("Categoría:       " + categoria);
    }
}

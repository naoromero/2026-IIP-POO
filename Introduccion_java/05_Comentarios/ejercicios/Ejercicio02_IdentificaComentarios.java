/**
 * EJERCICIO 02 — Identifica comentarios buenos y malos
 * Nivel: Básico-Intermedio
 *
 * INSTRUCCIONES:
 * Analiza cada comentario en este programa y decide si es un
 * comentario BUENO (útil, explica el porqué) o MALO (innecesario,
 * repite el código, o está desactualizado).
 *
 * Para cada comentario marcado con [?], escribe B (bueno) o M (malo)
 * y una breve justificación en la línea siguiente.
 *
 * Luego:
 * 1. Elimina o reemplaza todos los comentarios malos.
 * 2. Verifica que el programa compile y ejecute correctamente.
 *
 * OBJETIVO: Desarrollar criterio para escribir comentarios de calidad.
 */
public class Ejercicio02_IdentificaComentarios {

    public static void main(String[] args) {

        // [?] ANÁLISIS: ¿Este comentario es bueno o malo? ¿Por qué?
        // Declara la variable x con el valor 10
        int x = 10;

        // [?] ANÁLISIS: ¿Este comentario es bueno o malo? ¿Por qué?
        // Los índices de Java comienzan en 0, por eso restamos 1 al acceder al último elemento
        String[] nombres = {"Ana", "Pedro", "María"};
        String ultimo = nombres[nombres.length - 1];

        // [?] ANÁLISIS: ¿Este comentario es bueno o malo? ¿Por qué?
        // Suma x más 5
        int resultado = x + 5;

        /*
         * [?] ANÁLISIS: ¿Este comentario es bueno o malo? ¿Por qué?
         *
         * Usamos módulo en lugar de división porque necesitamos
         * solo el residuo para verificar si el número es impar.
         * Una alternativa sería (x & 1) == 1 pero es menos legible.
         */
        boolean esImpar = (x % 2) != 0;

        // [?] ANÁLISIS: ¿Este comentario es bueno o malo? ¿Por qué?
        // Imprime el resultado en la consola
        System.out.println("Resultado: " + resultado);

        // [?] ANÁLISIS: ¿Este comentario es bueno o malo? ¿Por qué?
        // Aumenta el precio — NOTA: el porcentaje fue cambiado de 15% a 20%
        // por nueva política de precios desde enero 2026
        double precio = 100.0;
        double precioAumentado = precio * 1.20;  // la línea dice *1.15 todavía

        // [?] ANÁLISIS: ¿Este comentario es bueno o malo? ¿Por qué?
        // TODO: validar que 'precio' no sea negativo antes de calcular
        System.out.println("Precio aumentado: " + precioAumentado);

        System.out.println("¿Es impar? " + esImpar);
        System.out.println("Último nombre: " + ultimo);
    }
}

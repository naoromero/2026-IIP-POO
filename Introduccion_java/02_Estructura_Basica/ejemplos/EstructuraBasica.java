/**
 * EJEMPLO 01 — Estructura básica de un programa Java
 *
 * Este programa demuestra los elementos fundamentales de todo
 * programa Java: clase, método main, sentencias y salida en consola.
 *
 * Para compilar: javac EstructuraBasica.java
 * Para ejecutar: java EstructuraBasica
 */
public class EstructuraBasica {   // [1] Declaración de la clase pública

    // [2] El método main: punto de entrada obligatorio de todo programa Java.
    //     La JVM busca exactamente esta firma para iniciar la ejecución.
    public static void main(String[] args) {

        // [3] Sentencias de impresión — cada una termina con punto y coma

        // println agrega un salto de línea al final
        System.out.println("=== Estructura básica de Java ===");

        // print NO agrega salto de línea — el texto continúa en la misma línea
        System.out.print("Este texto ");
        System.out.print("está en ");
        System.out.println("una sola línea.");   // este sí baja la línea

        // Línea en blanco (println sin argumentos)
        System.out.println();

        // printf permite dar formato al texto
        // %s = String, %d = entero, %f = decimal, %n = salto de línea
        System.out.printf("Nombre: %s%n", "Curso de Java");
        System.out.printf("Versión Java: %s%n", System.getProperty("java.version"));
        System.out.printf("Año de inicio de Java: %d%n", 1995);

        System.out.println();

        // [4] Secuencias de escape dentro de cadenas
        System.out.println("Secuencias de escape:");
        System.out.println("Salto de línea → \\n");
        System.out.println("Tabulación    → \\t");
        System.out.println("Ejemplo con \\t: Nombre\tApellido\tEdad");
        System.out.println("Comillas: Ella dijo \"Hola\"");

        System.out.println();

        // [5] Concatenación con el operador +
        String nombre = "Estudiante";   // variable de texto

        int modulo = 2;                  // variable numérica
        System.out.println("Bienvenido, " + nombre + " — Módulo " + modulo);

    }   // fin del método main

}   // fin de la clase EstructuraBasica

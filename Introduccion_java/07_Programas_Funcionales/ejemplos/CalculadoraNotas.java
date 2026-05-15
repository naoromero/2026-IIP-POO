import java.util.Scanner;

/**
 * EJEMPLO 01 — Calculadora de notas universitaria
 *
 * Programa completo que integra todos los conceptos del curso:
 * tipos de datos, operadores, control de flujo, Scanner y métodos.
 *
 * El programa:
 * 1. Solicita el número de asignaturas al usuario.
 * 2. Para cada asignatura, pide nombre y nota.
 * 3. Calcula el promedio general.
 * 4. Clasifica cada nota y el promedio general.
 * 5. Determina si el estudiante está en riesgo académico.
 * 6. Imprime un resumen formateado.
 *
 * Para compilar: javac CalculadoraNotas.java
 * Para ejecutar: java CalculadoraNotas
 *
 * @author Curso Introducción a Java
 * @version 1.0
 */
public class CalculadoraNotas {

    /** Nota mínima para aprobar. */
    public static final double NOTA_MINIMA_APROBACION = 60.0;

    /** Nota a partir de la cual el estudiante está en alerta académica. */
    public static final double NOTA_ALERTA = 70.0;

    /**
     * Clasifica una nota numérica en letra.
     *
     * @param nota La nota a clasificar (0.0 a 100.0).
     * @return La letra correspondiente con descripción.
     */
    public static String clasificar(double nota) {
        if (nota >= 90) return "A (Excelente)";
        if (nota >= 80) return "B (Muy Bueno)";
        if (nota >= 70) return "C (Bueno)";
        if (nota >= 60) return "D (Suficiente)";
        return "F (Reprobado)";
    }

    /**
     * Punto de entrada del programa.
     *
     * @param args No se usan argumentos en este programa.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    CALCULADORA DE NOTAS — UNAH      ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.println();

        // Leer nombre del estudiante
        System.out.print("Nombre del estudiante: ");
        String nombreEstudiante = sc.nextLine();

        // Validar número de asignaturas (debe ser entre 1 y 10)
        int numAsignaturas = 0;
        do {
            System.out.print("Número de asignaturas (1-10): ");
            numAsignaturas = sc.nextInt();
            if (numAsignaturas < 1 || numAsignaturas > 10) {
                System.out.println("  → Debe ser entre 1 y 10. Intenta de nuevo.");
            }
        } while (numAsignaturas < 1 || numAsignaturas > 10);

        sc.nextLine();  // consumir el \n que quedó del nextInt()

        // Arreglos para almacenar nombres y notas de las asignaturas
        String[] nombres = new String[numAsignaturas];
        double[] notas   = new double[numAsignaturas];

        System.out.println();
        System.out.println("Ingresa los datos de cada asignatura:");
        System.out.println("-".repeat(40));

        // Leer datos de cada asignatura
        for (int i = 0; i < numAsignaturas; i++) {
            System.out.printf("Asignatura %d:%n", i + 1);

            System.out.print("  Nombre: ");
            nombres[i] = sc.nextLine();

            // Validar que la nota esté en rango correcto
            do {
                System.out.print("  Nota (0-100): ");
                notas[i] = sc.nextDouble();
                if (notas[i] < 0 || notas[i] > 100) {
                    System.out.println("  → Nota fuera de rango. Debe ser 0-100.");
                }
            } while (notas[i] < 0 || notas[i] > 100);

            sc.nextLine();  // consumir el \n
            System.out.println();
        }

        // Calcular estadísticas
        double sumaNotas    = 0;
        double notaMaxima   = notas[0];
        double notaMinima   = notas[0];
        int    reprobadas   = 0;
        int    aprobadas    = 0;

        for (int i = 0; i < numAsignaturas; i++) {
            sumaNotas += notas[i];

            if (notas[i] > notaMaxima) notaMaxima = notas[i];
            if (notas[i] < notaMinima) notaMinima = notas[i];

            if (notas[i] >= NOTA_MINIMA_APROBACION) {
                aprobadas++;
            } else {
                reprobadas++;
            }
        }

        double promedio = sumaNotas / numAsignaturas;

        // Imprimir reporte final
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           REPORTE ACADÉMICO          ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.printf("Estudiante: %s%n%n", nombreEstudiante);

        System.out.println("DETALLE POR ASIGNATURA:");
        System.out.printf("%-25s %8s %s%n", "Asignatura", "Nota", "Clasificación");
        System.out.println("-".repeat(55));

        for (int i = 0; i < numAsignaturas; i++) {
            System.out.printf("%-25s %8.1f %s%n",
                nombres[i], notas[i], clasificar(notas[i]));
        }

        System.out.println("-".repeat(55));
        System.out.printf("%-25s %8.1f %s%n", "PROMEDIO GENERAL", promedio, clasificar(promedio));

        System.out.println();
        System.out.println("RESUMEN:");
        System.out.printf("  Asignaturas aprobadas:   %d/%d%n", aprobadas, numAsignaturas);
        System.out.printf("  Asignaturas reprobadas:  %d/%d%n", reprobadas, numAsignaturas);
        System.out.printf("  Nota más alta:           %.1f%n", notaMaxima);
        System.out.printf("  Nota más baja:           %.1f%n", notaMinima);

        // Determinar estado académico
        System.out.println();
        if (promedio >= 80.0) {
            System.out.println("ESTADO: Excelente rendimiento académico.");
        } else if (promedio >= NOTA_ALERTA) {
            System.out.println("ESTADO: Rendimiento aceptable.");
        } else if (promedio >= NOTA_MINIMA_APROBACION) {
            System.out.println("ESTADO: ALERTA — Rendimiento por debajo de lo esperado.");
        } else {
            System.out.println("ESTADO: RIESGO ACADÉMICO — Requiere atención inmediata.");
        }

        sc.close();
    }
}

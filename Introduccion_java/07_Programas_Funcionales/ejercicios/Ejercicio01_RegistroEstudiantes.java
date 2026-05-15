import java.util.Scanner;

/**
 * EJERCICIO 01 — Sistema de registro de estudiantes
 * Nivel: Intermedio
 *
 * INSTRUCCIONES:
 * Implementa un programa que registre hasta 5 estudiantes y
 * genere estadísticas del grupo.
 *
 * EL PROGRAMA DEBE:
 * 1. Pedir al usuario cuántos estudiantes registrar (1-5).
 * 2. Para cada estudiante pedir:
 *    - Nombre completo
 *    - Número de cuenta (entero)
 *    - Nota final (0.0 a 100.0, validar el rango)
 * 3. Al finalizar, mostrar:
 *    - Lista de todos los estudiantes con su nota y estado (Aprobado/Reprobado)
 *    - El promedio del grupo
 *    - La nota más alta y el nombre del estudiante que la obtuvo
 *    - La nota más baja y el nombre del estudiante que la obtuvo
 *    - Cuántos aprobaron y cuántos reprobaron
 *    - Si el promedio del grupo es mayor o igual a 70, imprimir "Grupo con buen rendimiento",
 *      si es entre 60 y 69 imprimir "Grupo en alerta", si es menor a 60 "Grupo en riesgo".
 *
 * MUESTRA DE SALIDA (con 3 estudiantes de ejemplo):
 *   ===== REGISTRO DE ESTUDIANTES =====
 *   Registrar: 3 estudiantes
 *
 *   Estudiante 1:
 *     Nombre:    Ana López
 *     N° Cuenta: 20211001
 *     Nota:      88.5
 *
 *   Estudiante 2:
 *     Nombre:    Pedro Gil
 *     N° Cuenta: 20211002
 *     Nota:      55.0
 *
 *   Estudiante 3:
 *     Nombre:    María Paz
 *     N° Cuenta: 20211003
 *     Nota:      72.0
 *
 *   ===== REPORTE DEL GRUPO =====
 *   N°  Nombre            Nota    Estado
 *   ----------------------------------------
 *   1   Ana López         88.5    Aprobado
 *   2   Pedro Gil         55.0    Reprobado
 *   3   María Paz         72.0    Aprobado
 *   ----------------------------------------
 *   Promedio del grupo:  71.83
 *   Nota más alta: 88.5 - Ana López
 *   Nota más baja: 55.0 - Pedro Gil
 *   Aprobados: 2 | Reprobados: 1
 *   DIAGNÓSTICO: Grupo con buen rendimiento
 *
 * OBJETIVO: Integrar Scanner, arreglos, estructuras de control y
 * todas las herramientas vistas en el curso.
 */
public class Ejercicio01_RegistroEstudiantes {

    // TODO 1: Declara la constante para la nota mínima de aprobación
    // public static final double NOTA_APROBACION = ???;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== REGISTRO DE ESTUDIANTES =====");

        // TODO 2: Leer y validar el número de estudiantes (1-5)
        int n = 0;
        // do { ... } while (...);

        sc.nextLine();  // consumir el \n

        // TODO 3: Declara arreglos para nombres, cuentas y notas
        // String[] nombres  = new String[n];
        // long[]   cuentas  = new long[n];
        // double[] notas    = new double[n];

        // TODO 4: Bucle para leer los datos de cada estudiante
        for (int i = 0; i < n; i++) {
            System.out.println("\nEstudiante " + (i + 1) + ":");

            // TODO 4a: leer nombre
            // TODO 4b: leer número de cuenta
            // TODO 4c: leer y validar nota (0-100)
        }

        // TODO 5: Calcular estadísticas
        // - suma de notas para el promedio
        // - nota máxima y el índice del estudiante que la tiene
        // - nota mínima y el índice del estudiante que la tiene
        // - contadores de aprobados y reprobados

        // TODO 6: Imprimir el reporte del grupo con tabla formateada

        // TODO 7: Imprimir las estadísticas finales

        // TODO 8: Imprimir el diagnóstico del grupo según el promedio

        sc.close();
    }
}

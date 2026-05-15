/**
 * EJERCICIO 01 — Clasificador de notas con if-else if
 * Nivel: Básico
 *
 * INSTRUCCIONES:
 * Implementa un clasificador de notas universitarias que, dado un
 * arreglo de notas, imprima la letra y categoría correspondiente.
 *
 * TABLA DE CLASIFICACIÓN:
 *   90 - 100 → A   (Excelente)
 *   80 -  89 → B   (Muy Bueno)
 *   70 -  79 → C   (Bueno)
 *   60 -  69 → D   (Suficiente)
 *    0 -  59 → F   (Reprobado)
 *
 * DATOS DE PRUEBA:
 *   double[] notas = {95, 82, 71, 63, 55, 100, 0, 75, 88, 60};
 *
 * SALIDA ESPERADA:
 *   Nota:  95.0 → A (Excelente)
 *   Nota:  82.0 → B (Muy Bueno)
 *   Nota:  71.0 → C (Bueno)
 *   Nota:  63.0 → D (Suficiente)
 *   Nota:  55.0 → F (Reprobado)
 *   Nota: 100.0 → A (Excelente)
 *   Nota:   0.0 → F (Reprobado)
 *   Nota:  75.0 → C (Bueno)
 *   Nota:  88.0 → B (Muy Bueno)
 *   Nota:  60.0 → D (Suficiente)
 *   ----------------------------
 *   Total de notas procesadas: 10
 *   Aprobados: 8
 *   Reprobados: 2
 *
 * OBJETIVO: Practicar if-else if y bucles for para procesar datos.
 */
public class Ejercicio01_ClasificadorNotas {

    public static void main(String[] args) {

        double[] notas = {95, 82, 71, 63, 55, 100, 0, 75, 88, 60};

        int aprobados  = 0;
        int reprobados = 0;

        // TODO 1: Recorre el arreglo de notas con un bucle for
        for (int i = 0; i < notas.length; i++) {
            double nota = notas[i];
            String clasificacion;

            // TODO 2: Implementa la clasificación con if-else if
            // Asigna a 'clasificacion' la cadena correspondiente, por ejemplo "A (Excelente)"
            clasificacion = "???";  // reemplaza con el if-else if

            // TODO 3: Imprime el resultado con formato
            // System.out.printf("Nota: %5.1f → %s%n", nota, clasificacion);

            // TODO 4: Acumula contadores de aprobados y reprobados
            // (aprobado si nota >= 60)
        }

        // TODO 5: Imprime el resumen final
        System.out.println("----------------------------");
        System.out.println("Total de notas procesadas: " + notas.length);
        // System.out.println("Aprobados: " + aprobados);
        // System.out.println("Reprobados: " + reprobados);
    }
}

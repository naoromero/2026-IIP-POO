/**
 * EJEMPLO 02 — Estructuras de iteración: for, while, do-while
 *
 * Demuestra el uso de los tres tipos de bucles en Java con
 * ejemplos prácticos y progresivos en complejidad.
 *
 * Para compilar: javac EstructurasIteracion.java
 * Para ejecutar: java EstructurasIteracion
 */
public class EstructurasIteracion {

    public static void main(String[] args) {

        // =============================================
        // BUCLE FOR: número de iteraciones conocido
        // =============================================
        System.out.println("=== BUCLE FOR ===");

        // Contar del 1 al 5
        System.out.print("Conteo: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Suma de los primeros 10 números naturales
        int suma = 0;
        for (int i = 1; i <= 10; i++) {
            suma += i;
        }
        System.out.println("Suma 1..10 = " + suma);  // 55

        // Tabla de multiplicar del 7
        System.out.println("\nTabla del 7:");
        for (int i = 1; i <= 10; i++) {
            System.out.printf("7 x %2d = %2d%n", i, 7 * i);
        }

        // For con decremento
        System.out.print("\nCuenta regresiva: ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println("¡Despegue!");

        // =============================================
        // BUCLE WHILE: número de iteraciones desconocido
        // =============================================
        System.out.println("\n=== BUCLE WHILE ===");

        // Simular un proceso hasta alcanzar un umbral
        double saldo = 1000.0;
        double interesMensual = 0.05;  // 5% mensual
        int mes = 0;

        System.out.println("Crecimiento de saldo con interés mensual del 5%:");
        while (saldo < 2000.0) {
            saldo *= (1 + interesMensual);
            mes++;
            System.out.printf("Mes %2d: L. %.2f%n", mes, saldo);
        }
        System.out.println("Saldo duplicado en " + mes + " meses.");

        // =============================================
        // BUCLE DO-WHILE: se ejecuta al menos una vez
        // =============================================
        System.out.println("\n=== BUCLE DO-WHILE ===");

        // Simular validación de entrada (siempre procesa al menos una vez)
        int valor = 15;   // cambia este valor para probar distintos casos
        int intentos = 0;

        do {
            System.out.println("Procesando valor: " + valor);
            valor -= 5;
            intentos++;
        } while (valor > 0);

        System.out.println("Procesamiento completado en " + intentos + " iteraciones.");

        // =============================================
        // BREAK Y CONTINUE
        // =============================================
        System.out.println("\n=== BREAK Y CONTINUE ===");

        // BREAK: sale del bucle cuando encuentra el primer par
        System.out.print("Números hasta encontrar el primero divisible por 7: ");
        for (int i = 1; i <= 100; i++) {
            System.out.print(i + " ");
            if (i % 7 == 0) {
                System.out.println(" ← (¡encontrado!)");
                break;
            }
        }

        // CONTINUE: salta los números impares, solo imprime pares
        System.out.print("Solo pares del 1 al 20: ");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) continue;   // si es impar, salta a la siguiente iteración
            System.out.print(i + " ");
        }
        System.out.println();

        // =============================================
        // BUCLES ANIDADOS
        // =============================================
        System.out.println("\n=== BUCLES ANIDADOS: TRIÁNGULO DE ASTERISCOS ===");

        int filas = 5;
        for (int fila = 1; fila <= filas; fila++) {
            for (int estrella = 1; estrella <= fila; estrella++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("\n=== TABLA DE MULTIPLICAR (bucles anidados) ===");
        System.out.print("   ");
        for (int j = 1; j <= 5; j++) {
            System.out.printf("%4d", j);
        }
        System.out.println();
        System.out.println("   " + "----".repeat(5));

        for (int i = 1; i <= 5; i++) {
            System.out.printf("%2d |", i);
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}

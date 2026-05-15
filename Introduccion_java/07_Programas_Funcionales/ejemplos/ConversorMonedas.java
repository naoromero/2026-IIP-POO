import java.util.Scanner;

/**
 * EJEMPLO 02 — Conversor de monedas interactivo
 *
 * Programa que convierte entre Lempiras (HNL), Dólares (USD) y Euros (EUR).
 * Demuestra el uso de Scanner, switch, constantes y estructuras de control
 * integradas en un programa completo e interactivo.
 *
 * Para compilar: javac ConversorMonedas.java
 * Para ejecutar: java ConversorMonedas
 *
 * @author Curso Introducción a Java
 * @version 1.0
 */
public class ConversorMonedas {

    // Tasas de cambio respecto al Lempira (HNL)
    // Valores de referencia — actualizar según el mercado
    static final double USD_A_HNL = 24.70;   // 1 USD = 24.70 HNL
    static final double EUR_A_HNL = 26.90;   // 1 EUR = 26.90 HNL

    /**
     * Convierte una cantidad de la moneda origen a la moneda destino.
     *
     * @param cantidad El monto a convertir.
     * @param origen   Código de la moneda origen (1=HNL, 2=USD, 3=EUR).
     * @param destino  Código de la moneda destino (1=HNL, 2=USD, 3=EUR).
     * @return La cantidad convertida, o -1 si los códigos son inválidos.
     */
    public static double convertir(double cantidad, int origen, int destino) {
        // Primero convertimos todo a Lempiras, luego a la moneda destino

        double enLempiras;

        // Convertir origen → HNL
        switch (origen) {
            case 1: enLempiras = cantidad;              break;  // ya es HNL
            case 2: enLempiras = cantidad * USD_A_HNL;  break;  // USD → HNL
            case 3: enLempiras = cantidad * EUR_A_HNL;  break;  // EUR → HNL
            default: return -1;
        }

        // Convertir HNL → destino
        switch (destino) {
            case 1: return enLempiras;                  // HNL
            case 2: return enLempiras / USD_A_HNL;      // HNL → USD
            case 3: return enLempiras / EUR_A_HNL;      // HNL → EUR
            default: return -1;
        }
    }

    /** Retorna el símbolo de la moneda dado su código. */
    public static String simboloMoneda(int codigo) {
        switch (codigo) {
            case 1: return "L.";     // Lempiras
            case 2: return "USD";    // Dólares
            case 3: return "EUR";    // Euros
            default: return "???";
        }
    }

    /** Retorna el nombre de la moneda dado su código. */
    public static String nombreMoneda(int codigo) {
        switch (codigo) {
            case 1: return "Lempiras (HNL)";
            case 2: return "Dólares (USD)";
            case 3: return "Euros (EUR)";
            default: return "Moneda desconocida";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║      CONVERSOR DE MONEDAS          ║");
        System.out.println("╚════════════════════════════════════╝");

        // Bucle principal: permite múltiples conversiones
        while (continuar) {
            System.out.println();
            System.out.println("Monedas disponibles:");
            System.out.println("  1. Lempiras (HNL)");
            System.out.println("  2. Dólares  (USD)");
            System.out.println("  3. Euros    (EUR)");
            System.out.println("  0. Salir");

            // Leer y validar moneda origen
            int origen = -1;
            while (origen < 0 || origen > 3) {
                System.out.print("\nConvertir DE (0-3): ");
                origen = sc.nextInt();
                if (origen == 0) { continuar = false; break; }
                if (origen < 1 || origen > 3) System.out.println("  Opción inválida.");
            }

            if (!continuar) break;

            // Leer y validar moneda destino
            int destino = -1;
            while (destino < 1 || destino > 3) {
                System.out.print("Convertir A  (1-3): ");
                destino = sc.nextInt();
                if (destino < 1 || destino > 3) System.out.println("  Opción inválida.");
            }

            // Leer y validar monto
            double monto = -1;
            while (monto < 0) {
                System.out.print("Monto a convertir:  ");
                monto = sc.nextDouble();
                if (monto < 0) System.out.println("  El monto no puede ser negativo.");
            }

            // Realizar conversión
            double resultado = convertir(monto, origen, destino);

            // Mostrar resultado
            System.out.println();
            System.out.println("─".repeat(40));
            System.out.printf("  %s %-12.2f%n", simboloMoneda(origen), monto);
            System.out.printf("  = %s %-12.2f%n", simboloMoneda(destino), resultado);
            System.out.printf("  (%s → %s)%n", nombreMoneda(origen), nombreMoneda(destino));
            System.out.println("─".repeat(40));
        }

        System.out.println("\n¡Hasta luego!");
        sc.close();
    }
}

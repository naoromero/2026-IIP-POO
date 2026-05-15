/**
 * EJEMPLO 01 — Tipos primitivos y sus características
 *
 * Demuestra la declaración, inicialización y uso de cada uno
 * de los 8 tipos primitivos de Java, mostrando sus rangos y particularidades.
 *
 * Para compilar: javac TiposPrimitivos.java
 * Para ejecutar: java TiposPrimitivos
 */
public class TiposPrimitivos {

    public static void main(String[] args) {

        // ==========================================
        // TIPOS ENTEROS
        // ==========================================

        byte  edadMinima    = 18;          // rango: -128 a 127
        short codigoPostal  = 11101;       // rango: -32768 a 32767
        int   poblacionCity = 1_500_000;   // el _ mejora la lectura
        long  distanciaLuz  = 9_460_730_472_580_800L;  // necesita L al final

        System.out.println("=== TIPOS ENTEROS ===");
        System.out.printf("byte  (edad mínima):      %d%n", edadMinima);
        System.out.printf("short (código postal):    %d%n", codigoPostal);
        System.out.printf("int   (población):        %,d%n", poblacionCity); // %,d agrega separador de miles
        System.out.printf("long  (año luz en km):    %,d%n", distanciaLuz);

        System.out.println();
        System.out.println("Rangos de tipos enteros:");
        System.out.printf("  byte  máximo: %d, mínimo: %d%n", Byte.MAX_VALUE, Byte.MIN_VALUE);
        System.out.printf("  short máximo: %d, mínimo: %d%n", Short.MAX_VALUE, Short.MIN_VALUE);
        System.out.printf("  int   máximo: %,d%n", Integer.MAX_VALUE);
        System.out.printf("  long  máximo: %,d%n", Long.MAX_VALUE);

        System.out.println();

        // ==========================================
        // TIPOS DECIMALES
        // ==========================================

        float  precioProducto = 29.99f;     // necesita f al final
        double alturaPersona  = 1.7523;     // double: mayor precisión

        System.out.println("=== TIPOS DECIMALES ===");
        System.out.printf("float  (precio):   %.2f%n", precioProducto);  // %.2f = 2 decimales
        System.out.printf("double (altura):   %.4f%n", alturaPersona);   // %.4f = 4 decimales

        // Problema de precisión con float
        float  sumFloat  = 0.1f + 0.2f;
        double sumDouble = 0.1  + 0.2;
        System.out.printf("0.1 + 0.2 con float:  %f%n", sumFloat);   // imprecisión
        System.out.printf("0.1 + 0.2 con double: %f%n", sumDouble);  // más preciso

        System.out.println();

        // ==========================================
        // TIPO CARACTER
        // ==========================================

        char inicial      = 'J';
        char digito       = '7';
        char especial     = '$';
        char siguiente    = (char)(inicial + 1);  // 'J' + 1 = 'K'

        System.out.println("=== TIPO CHAR ===");
        System.out.println("Inicial: " + inicial);
        System.out.println("Siguiente letra: " + siguiente);
        System.out.println("Valor numérico de 'A': " + (int)'A');  // 65

        System.out.println();

        // ==========================================
        // TIPO BOOLEANO
        // ==========================================

        boolean esMayorDeEdad = edadMinima >= 18;   // resultado de comparación
        boolean tieneDescuento = false;
        boolean puedeIngresar = esMayorDeEdad && !tieneDescuento;

        System.out.println("=== TIPO BOOLEAN ===");
        System.out.println("¿Es mayor de edad?  " + esMayorDeEdad);
        System.out.println("¿Tiene descuento?   " + tieneDescuento);
        System.out.println("¿Puede ingresar?    " + puedeIngresar);

        System.out.println();

        // ==========================================
        // CONSTANTES con final
        // ==========================================

        final double PI           = 3.14159265358979;
        final int    DIAS_SEMANA  = 7;
        final String UNIVERSIDAD  = "UNAH";

        System.out.println("=== CONSTANTES ===");
        System.out.println("PI = " + PI);
        System.out.println("Días en la semana: " + DIAS_SEMANA);
        System.out.println("Universidad: " + UNIVERSIDAD);
    }
}

/**
 * EJEMPLO 02 — Conversión de tipos (Casting)
 *
 * Demuestra la conversión entre tipos primitivos (implícita y explícita)
 * y la conversión entre String y tipos numéricos.
 *
 * Para compilar: javac ConversionTipos.java
 * Para ejecutar: java ConversionTipos
 */
public class ConversionTipos {

    public static void main(String[] args) {

        System.out.println("=== CONVERSIÓN IMPLÍCITA (Widening) ===");
        // De menor a mayor capacidad: Java la hace automáticamente
        // byte → short → int → long → float → double

        byte  b = 42;
        short s = b;       // byte → short: automático
        int   i = s;       // short → int:  automático
        long  l = i;       // int → long:   automático
        float f = l;       // long → float: automático
        double d = f;      // float → double: automático

        System.out.println("byte   original: " + b);
        System.out.println("short  (b→s):    " + s);
        System.out.println("int    (s→i):    " + i);
        System.out.println("long   (i→l):    " + l);
        System.out.println("float  (l→f):    " + f);
        System.out.println("double (f→d):    " + d);

        System.out.println();
        System.out.println("=== CONVERSIÓN EXPLÍCITA (Narrowing / Casting) ===");
        // De mayor a menor capacidad: el programador debe indicarlo explícitamente
        // Se puede perder información

        double precio   = 19.95;
        int    entero   = (int) precio;    // se trunca — se pierde .95
        byte   pequeño  = (byte) 200;      // 200 no cabe en byte (max 127) → desbordamiento

        System.out.printf("double → int  (%.2f → %d): se pierde la parte decimal%n", precio, entero);
        System.out.println("int → byte  (200 → " + pequeño + "): desbordamiento");

        // Ejemplo práctico: calcular porcentaje
        int totalEstudiantes = 35;
        int aprobados        = 28;
        double porcentaje    = (double) aprobados / totalEstudiantes * 100;
        // sin el cast a double: 28/35 = 0 (división entera)

        System.out.printf("%nPorcentaje de aprobados: %.1f%%%n", porcentaje);

        System.out.println();
        System.out.println("=== CONVERSIÓN String ↔ NÚMERO ===");

        // String → número
        String strEdad   = "22";
        String strPrecio = "45.75";

        int    edadParsed    = Integer.parseInt(strEdad);
        double precioParsed  = Double.parseDouble(strPrecio);

        System.out.println("String \"22\" → int:    " + edadParsed);
        System.out.println("String \"45.75\" → double: " + precioParsed);

        // Número → String
        int    numero = 100;
        String texto1 = String.valueOf(numero);      // forma recomendada
        String texto2 = Integer.toString(numero);    // alternativa
        String texto3 = "" + numero;                 // funciona pero menos explícita

        System.out.println("int 100 → String: \"" + texto1 + "\"");

        // Operación para verificar que el parsing funcionó
        System.out.println("Suma con valores parseados: " + (edadParsed + 3));
        System.out.println("Suma con valores parseados: " + (precioParsed + 10.0));

        System.out.println();
        System.out.println("=== CHAR ↔ INT ===");
        // Los caracteres tienen un valor numérico (código Unicode/ASCII)
        char   letra   = 'A';
        int    codigo  = letra;              // char → int: automático
        char   sigLet  = (char)(letra + 1); // int → char: requiere cast

        System.out.println("'A' como int:        " + codigo);
        System.out.println("'A' + 1 como char:   " + sigLet);
    }
}

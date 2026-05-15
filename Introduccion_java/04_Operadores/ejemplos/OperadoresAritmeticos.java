/**
 * EJEMPLO 01 — Operadores aritméticos y de asignación
 *
 * Demuestra el uso de todos los operadores matemáticos de Java,
 * incluyendo casos especiales como la división entera y el módulo.
 *
 * Para compilar: javac OperadoresAritmeticos.java
 * Para ejecutar: java OperadoresAritmeticos
 */
public class OperadoresAritmeticos {

    public static void main(String[] args) {

        System.out.println("=== OPERADORES ARITMÉTICOS BÁSICOS ===");

        int a = 17, b = 5;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));    // 22
        System.out.println("a - b = " + (a - b));    // 12
        System.out.println("a * b = " + (a * b));    // 85
        System.out.println("a / b = " + (a / b));    // 3 ← división entera
        System.out.println("a % b = " + (a % b));    // 2 ← residuo de 17/5

        System.out.println();
        System.out.println("=== DIVISIÓN ENTERA vs DECIMAL ===");

        int    p = 10, q = 3;
        int    divEntera  = p / q;
        double divDecimal = (double) p / q;   // cast para obtener resultado decimal

        System.out.println(p + " / " + q + " (entera)  = " + divEntera);
        System.out.println(p + " / " + q + " (decimal) = " + divDecimal);

        System.out.println();
        System.out.println("=== USO PRÁCTICO DEL MÓDULO (%) ===");

        // Verificar paridad
        int numero = 48;
        System.out.println(numero + " es par:  " + (numero % 2 == 0));

        // Obtener el último dígito de un número
        int n = 12345;
        System.out.println("Último dígito de " + n + ": " + (n % 10));

        // Saber cuántas horas y minutos tiene un bloque de minutos
        int totalMinutos = 137;
        int horas    = totalMinutos / 60;
        int minutos  = totalMinutos % 60;
        System.out.println(totalMinutos + " minutos = " + horas + "h " + minutos + "min");

        System.out.println();
        System.out.println("=== OPERADORES DE ASIGNACIÓN COMPUESTA ===");

        int puntos = 100;
        System.out.println("Puntos iniciales: " + puntos);

        puntos += 50;   // puntos = puntos + 50
        System.out.println("Después de += 50: " + puntos);

        puntos -= 30;   // puntos = puntos - 30
        System.out.println("Después de -= 30: " + puntos);

        puntos *= 2;    // puntos = puntos * 2
        System.out.println("Después de *= 2:  " + puntos);

        puntos /= 5;    // puntos = puntos / 5
        System.out.println("Después de /= 5:  " + puntos);

        puntos %= 7;    // puntos = puntos % 7
        System.out.println("Después de %= 7:  " + puntos);

        System.out.println();
        System.out.println("=== INCREMENTO Y DECREMENTO ===");

        int x = 10;
        System.out.println("x = " + x);

        System.out.println("x++ (post): " + x++);  // imprime 10, luego x = 11
        System.out.println("x ahora es: " + x);    // 11

        System.out.println("++x (pre):  " + ++x);  // x = 12, imprime 12
        System.out.println("x ahora es: " + x);    // 12

        System.out.println("x-- (post): " + x--);  // imprime 12, luego x = 11
        System.out.println("x ahora es: " + x);    // 11

        System.out.println();
        System.out.println("=== EJEMPLO PRÁCTICO: CÁLCULO DE VUELTO ===");

        double precioProducto = 47.50;
        double pagoCon        = 100.00;
        double vuelto         = pagoCon - precioProducto;

        System.out.printf("Precio:      L. %.2f%n", precioProducto);
        System.out.printf("Pago con:    L. %.2f%n", pagoCon);
        System.out.printf("Vuelto:      L. %.2f%n", vuelto);
    }
}

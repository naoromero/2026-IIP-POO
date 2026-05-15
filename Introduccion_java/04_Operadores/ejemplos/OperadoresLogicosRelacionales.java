/**
 * EJEMPLO 02 — Operadores relacionales, lógicos y ternario
 *
 * Demuestra cómo se usan los operadores de comparación y lógicos
 * para tomar decisiones, con ejemplos del mundo real.
 *
 * Para compilar: javac OperadoresLogicosRelacionales.java
 * Para ejecutar: java OperadoresLogicosRelacionales
 */
public class OperadoresLogicosRelacionales {

    public static void main(String[] args) {

        System.out.println("=== OPERADORES RELACIONALES ===");

        int edadEst = 22;
        double indice = 75.5;

        // Cada expresión evalúa a true o false
        System.out.println("edadEst = " + edadEst + ", indice = " + indice);
        System.out.println("edadEst >= 18: " + (edadEst >= 18));     // true
        System.out.println("edadEst == 22: " + (edadEst == 22));     // true
        System.out.println("edadEst != 18: " + (edadEst != 18));     // true
        System.out.println("indice > 90:   " + (indice > 90));       // false
        System.out.println("indice <= 75.5:" + (indice <= 75.5));    // true

        System.out.println();
        System.out.println("=== COMPARACIÓN DE STRINGS ===");

        String carrera1 = "Sistemas";
        String carrera2 = "Sistemas";
        String carrera3 = new String("Sistemas");

        // == compara referencias de memoria, no el contenido
        System.out.println("carrera1 == carrera2:         " + (carrera1 == carrera2));       // true (por pool de strings)
        System.out.println("carrera1 == carrera3:         " + (carrera1 == carrera3));       // false (objetos distintos)
        System.out.println("carrera1.equals(carrera3):    " + carrera1.equals(carrera3));    // true (mismo contenido)
        System.out.println("equalsIgnoreCase:             " + "java".equalsIgnoreCase("JAVA")); // true

        System.out.println();
        System.out.println("=== OPERADORES LÓGICOS ===");

        boolean esAdulto       = edadEst >= 18;
        boolean tieneIndiceOK  = indice >= 70.0;
        boolean estaMatriculado = true;

        System.out.println("esAdulto:        " + esAdulto);
        System.out.println("tieneIndiceOK:   " + tieneIndiceOK);
        System.out.println("estaMatriculado: " + estaMatriculado);
        System.out.println();

        // AND (&&): todas las condiciones deben ser true
        boolean puedeTomarBeca = esAdulto && tieneIndiceOK && estaMatriculado;
        System.out.println("¿Puede tomar beca? (&&): " + puedeTomarBeca);

        // OR (||): basta con que una sea true
        boolean puedeGraduarse = tieneIndiceOK || estaMatriculado;
        System.out.println("¿Puede graduarse? (||):  " + puedeGraduarse);

        // NOT (!): invierte el valor
        boolean noMatriculado = !estaMatriculado;
        System.out.println("¿No matriculado?  (!):   " + noMatriculado);

        System.out.println();
        System.out.println("=== OPERADOR TERNARIO (?:) ===");

        // Sintaxis: condición ? valorSiTrue : valorSiFalse
        String estado = (indice >= 70.0) ? "Aprobado" : "Reprobado";
        System.out.println("Estado del estudiante: " + estado);

        String saludo = (edadEst >= 18) ? "Buenos días, adulto" : "Hola, menor";
        System.out.println(saludo);

        // Ternario anidado (usar con cuidado — puede reducir legibilidad)
        String clasificacion = (indice >= 90) ? "Excelente"
                             : (indice >= 80) ? "Muy bueno"
                             : (indice >= 70) ? "Bueno"
                             :                  "Reprobado";
        System.out.println("Clasificación (índice " + indice + "): " + clasificacion);

        System.out.println();
        System.out.println("=== SHORT-CIRCUIT EVALUATION ===");

        int divisor = 0;
        // Sin short-circuit: evaluaría 10/0 y daría ArithmeticException
        // Con &&: si divisor == 0 es true, NO evalúa el segundo operando
        boolean resultado = (divisor != 0) && (10 / divisor > 0);
        System.out.println("(divisor != 0) && (10/divisor > 0) = " + resultado);
        System.out.println("El short-circuit evitó una división entre cero.");
    }
}

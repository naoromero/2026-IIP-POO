/**
 * EJEMPLO 01 — Historia y contexto de Java
 *
 * Este programa no requiere lógica compleja; su propósito es mostrar
 * que Java puede ejecutarse desde la línea de comandos e imprimir
 * información, a la vez que ilustra datos clave de la historia del lenguaje.
 *
 * Para compilar: javac HistoriaJava.java
 * Para ejecutar: java HistoriaJava
 */
public class HistoriaJava {

    public static void main(String[] args) {

        // System.out.println() imprime una línea de texto en la consola
        System.out.println("==============================================");
        System.out.println("      LÍNEA DE TIEMPO DE JAVA");
        System.out.println("==============================================");

        // Cada llamada a println agrega una línea nueva automáticamente
        System.out.println("1991 — James Gosling inicia el Proyecto Green en Sun Microsystems.");
        System.out.println("1995 — Java 1.0 es lanzado al público.");
        System.out.println("1996 — Primer lanzamiento oficial del JDK 1.0.");
        System.out.println("2004 — Java 5: Generics, anotaciones, autoboxing.");
        System.out.println("2014 — Java 8: Lambdas y Streams (revolución funcional).");
        System.out.println("2010 — Oracle adquiere Sun Microsystems.");
        System.out.println("2021 — Java 17 LTS: versión de soporte largo.");
        System.out.println("2023 — Java 21 LTS: versión estable actual.");

        System.out.println();  // Línea en blanco para separar secciones

        System.out.println("==============================================");
        System.out.println("      COMPONENTES DEL ENTORNO JAVA");
        System.out.println("==============================================");
        System.out.println("JVM  → Máquina Virtual: ejecuta el bytecode.");
        System.out.println("JRE  → Entorno de ejecución: JVM + bibliotecas.");
        System.out.println("JDK  → Kit de desarrollo: JRE + compilador + herramientas.");

        System.out.println();

        // System.out.print() imprime sin salto de línea al final
        System.out.print("Versión de Java instalada en este sistema: ");
        System.out.println(System.getProperty("java.version"));  // Lee la versión del sistema

        System.out.print("Fabricante de esta JVM: ");
        System.out.println(System.getProperty("java.vendor"));

        System.out.print("Sistema operativo: ");
        System.out.println(System.getProperty("os.name"));
    }
}

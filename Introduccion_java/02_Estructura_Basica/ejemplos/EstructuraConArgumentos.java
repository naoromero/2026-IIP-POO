/**
 * EJEMPLO 02 — Uso de argumentos de línea de comandos
 *
 * Muestra cómo el array String[] args del método main puede recibir
 * valores externos al ejecutar el programa.
 *
 * Para compilar: javac EstructuraConArgumentos.java
 * Para ejecutar sin argumentos:  java EstructuraConArgumentos
 * Para ejecutar con argumentos:  java EstructuraConArgumentos Ana 21
 */
public class EstructuraConArgumentos {

    public static void main(String[] args) {

        System.out.println("=== Argumentos de línea de comandos ===");
        System.out.println();

        // args.length contiene la cantidad de argumentos recibidos
        System.out.println("Número de argumentos recibidos: " + args.length);
        System.out.println();

        if (args.length == 0) {
            // Si no se pasaron argumentos, mostramos un mensaje de ayuda
            System.out.println("No se pasaron argumentos.");
            System.out.println("Prueba ejecutar así:");
            System.out.println("  java EstructuraConArgumentos TuNombre TuEdad");

        } else {
            // Recorremos e imprimimos cada argumento recibido
            System.out.println("Argumentos recibidos:");
            for (int i = 0; i < args.length; i++) {
                // args[i] accede al argumento en la posición i (inicia en 0)
                System.out.println("  args[" + i + "] = " + args[i]);
            }

            // Si se pasaron nombre y edad como primeros dos argumentos
            if (args.length >= 2) {
                System.out.println();
                System.out.println("Hola, " + args[0] + ". Tienes " + args[1] + " años.");
            }
        }
    }
}

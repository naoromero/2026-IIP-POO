import java.util.Scanner;
import java.util.Random;

/**
 * EJERCICIO 02 — Juego de adivinanza de número
 * Nivel: Intermedio-Avanzado
 *
 * INSTRUCCIONES:
 * Implementa un juego en el que la computadora "piensa" un número
 * entre 1 y 100 y el jugador intenta adivinarlo.
 *
 * REGLAS DEL JUEGO:
 * 1. El programa genera un número aleatorio entre 1 y 100.
 * 2. El jugador tiene un máximo de 7 intentos.
 * 3. Después de cada intento, el programa dice:
 *    - "Muy bajo" si el número ingresado es menor al secreto.
 *    - "Muy alto" si el número ingresado es mayor al secreto.
 *    - "¡Adivinaste!" si es correcto.
 * 4. Al terminar (ganó o se agotaron los intentos), mostrar:
 *    - Si ganó: cuántos intentos usó y un mensaje de felicitación.
 *    - Si perdió: el número secreto y un mensaje de ánimo.
 * 5. Preguntar si el jugador quiere jugar de nuevo.
 *
 * PISTA PARA EL NÚMERO ALEATORIO:
 *   Random rand = new Random();
 *   int numeroSecreto = rand.nextInt(100) + 1;  // entre 1 y 100
 *
 * EJEMPLO DE EJECUCIÓN:
 *   === JUEGO DE ADIVINANZA ===
 *   Adivina el número entre 1 y 100. Tienes 7 intentos.
 *
 *   Intento 1/7: 50
 *   → Muy bajo. Pista: el número es mayor que 50.
 *
 *   Intento 2/7: 75
 *   → Muy alto. Pista: el número es menor que 75.
 *
 *   Intento 3/7: 62
 *   → ¡ADIVINASTE! El número era 62.
 *   Ganaste en 3 intentos. ¡Excelente!
 *
 *   ¿Jugar de nuevo? (s/n): n
 *   ¡Hasta luego!
 *
 * OBJETIVO: Aplicar Scanner, Random, bucles while, if-else y
 * estructuras de control avanzadas en un programa interactivo completo.
 */
public class Ejercicio02_JuegoAdivinanza {

    /** Número máximo de intentos permitidos. */
    public static final int MAX_INTENTOS = 7;

    public static void main(String[] args) {

        Scanner sc     = new Scanner(System.in);
        Random  rand   = new Random();
        String  respuesta = "s";

        System.out.println("╔══════════════════════════════╗");
        System.out.println("║    JUEGO DE ADIVINANZA       ║");
        System.out.println("╚══════════════════════════════╝");

        // TODO 1: Bucle principal del juego (mientras el jugador quiera jugar)
        while (respuesta.equalsIgnoreCase("s")) {

            // TODO 2: Generar número secreto aleatorio entre 1 y 100
            // int numeroSecreto = rand.nextInt(100) + 1;

            System.out.println("\nAdivina el número entre 1 y 100. Tienes " + MAX_INTENTOS + " intentos.");

            // TODO 3: Variables del juego
            int  intento    = 0;
            boolean adivinado = false;

            // TODO 4: Bucle de intentos (while con intento < MAX_INTENTOS && !adivinado)
            // Dentro del bucle:
            //   - Incrementar intento
            //   - Mostrar "Intento X/MAX_INTENTOS: " y leer el número del jugador
            //   - Validar que el número esté entre 1 y 100
            //   - Comparar con el número secreto y dar pista (Muy bajo / Muy alto / Adivinaste)
            //   - Si adivinó, poner adivinado = true

            // TODO 5: Resultado final de la ronda
            // Si adivinado: mostrar mensaje de victoria con número de intentos
            // Si no: mostrar mensaje de derrota con el número secreto

            // TODO 6: Clasificar el rendimiento del jugador según los intentos usados
            // 1-2 intentos: "¡Increíble! Eres un genio."
            // 3-4 intentos: "¡Muy bien! Excelente estrategia."
            // 5-6 intentos: "Bien. Sigue practicando."
            // 7 intentos:   "Justo a tiempo."

            // TODO 7: Preguntar si quiere jugar de nuevo
            System.out.print("\n¿Jugar de nuevo? (s/n): ");
            sc.nextLine();  // consumir \n
            respuesta = sc.nextLine();
        }

        System.out.println("\n¡Hasta luego!");
        sc.close();
    }
}

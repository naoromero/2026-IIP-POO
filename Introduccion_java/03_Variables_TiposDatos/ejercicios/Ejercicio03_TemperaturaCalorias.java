/**
 * EJERCICIO 03 — Conversor de temperatura y calorías
 * Nivel: Intermedio-Avanzado
 *
 * INSTRUCCIONES:
 * Usando variables y tipos de datos adecuados, implementa las siguientes
 * conversiones y cálculos:
 *
 * PARTE 1 — Temperatura:
 * Dado un valor en Celsius, calcula:
 *   - Fahrenheit: F = (C × 9/5) + 32
 *   - Kelvin:     K = C + 273.15
 *
 * PARTE 2 — Calorías a Joules:
 *   - 1 caloría = 4.184 joules
 *   Dado un valor en calorías, convierte a joules.
 *
 * PARTE 3 — Clasificación de temperatura (usa boolean):
 * Define un boolean para cada condición:
 *   - ¿Es temperatura de congelación? (0°C o menos)
 *   - ¿Es temperatura corporal normal? (entre 36°C y 37.5°C)
 *   - ¿Es temperatura de ebullición? (100°C o más)
 *
 * VALORES A USAR:
 *   - tempCelsius = 37.2  (temperatura corporal)
 *   - calorias = 2000     (consumo diario promedio)
 *
 * SALIDA ESPERADA:
 *   === CONVERSIÓN DE TEMPERATURA ===
 *   Celsius:      37.20 °C
 *   Fahrenheit:   98.96 °F
 *   Kelvin:       310.35 K
 *
 *   === CONVERSIÓN DE CALORÍAS ===
 *   Calorías:   2000.00 cal
 *   Joules:     8368.00 J
 *
 *   === CLASIFICACIÓN DE TEMPERATURA ===
 *   ¿Es congelación?         false
 *   ¿Es temperatura corporal? true
 *   ¿Es ebullición?          false
 *
 * OBJETIVO: Aplicar variables, tipos numéricos, constantes y booleanos
 * en un problema de cálculo científico.
 */
public class Ejercicio03_TemperaturaCalorias {

    public static void main(String[] args) {

        // TODO 1: Declara la constante para la conversión cal → J
        // final double JOULES_POR_CALORIA = ???;

        // TODO 2: Declara las variables de entrada
        double tempCelsius = 37.2;
        double calorias    = 2000;

        // TODO 3: Calcula Fahrenheit usando la fórmula: F = (C × 9/5) + 32
        double tempFahrenheit = 0; // reemplaza con la fórmula

        // TODO 4: Calcula Kelvin usando la fórmula: K = C + 273.15
        double tempKelvin = 0; // reemplaza con la fórmula

        // TODO 5: Imprime la sección de temperatura

        // TODO 6: Calcula los joules
        double joules = 0; // reemplaza con el cálculo

        // TODO 7: Imprime la sección de calorías

        // TODO 8: Declara los booleanos de clasificación
        // boolean esCongelacion    = ???;  (tempCelsius <= 0)
        // boolean esCorporal       = ???;  (tempCelsius >= 36.0 && tempCelsius <= 37.5)
        // boolean esEbullicion     = ???;  (tempCelsius >= 100)

        // TODO 9: Imprime la clasificación

    }
}

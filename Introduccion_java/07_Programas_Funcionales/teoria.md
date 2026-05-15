# Módulo 07 — Programas Básicos Funcionales

## 1. ¿Qué es un programa funcional básico?

En este contexto, un **programa funcional básico** es aquel que integra todos los conceptos aprendidos en los módulos anteriores para resolver un problema completo y real:

- Variables y tipos de datos
- Operadores
- Comentarios
- Estructuras de control
- Entrada de datos (usando `Scanner`)

---

## 2. Lectura de datos del usuario: la clase `Scanner`

Hasta ahora los valores estaban "quemados" en el código. Para hacer programas realmente interactivos, usamos `Scanner`:

```java
import java.util.Scanner;   // necesario al inicio del archivo

public class MiPrograma {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);  // crea el lector de consola

        System.out.print("Ingresa tu nombre: ");
        String nombre = sc.nextLine();    // lee una línea de texto

        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();          // lee un entero

        System.out.print("Ingresa tu nota: ");
        double nota = sc.nextDouble();    // lee un decimal

        System.out.println("Hola " + nombre + ", tienes " + edad + " años.");

        sc.close();   // buena práctica: cerrar el Scanner al final
    }
}
```

### Métodos principales de Scanner

| Método             | Lee                                       |
| ------------------ | ----------------------------------------- |
| `sc.nextLine()`    | Una línea completa de texto (hasta Enter) |
| `sc.next()`        | Una sola palabra (hasta espacio o Enter)  |
| `sc.nextInt()`     | Un número entero                          |
| `sc.nextDouble()`  | Un número decimal                         |
| `sc.nextBoolean()` | Un valor true/false                       |
| `sc.nextLong()`    | Un número entero largo                    |

> **Problema común**: después de `nextInt()` o `nextDouble()`, el carácter de nueva línea queda en el buffer. Si el siguiente read es `nextLine()`, leerá una línea vacía. Solución: agregar un `sc.nextLine()` vacío después del `nextInt()`.

```java
int numero = sc.nextInt();
sc.nextLine();              // ← consume el \n sobrante
String texto = sc.nextLine();   // ahora lee correctamente
```

---

## 3. Estrategia para construir un programa completo

Sigue estos pasos al diseñar un programa:

1. **Entender el problema**: ¿qué entrada recibo? ¿qué proceso hago? ¿qué salida genero?
2. **Declarar variables**: identifica los tipos de datos necesarios.
3. **Leer entradas**: usa `Scanner` para los datos del usuario.
4. **Procesar**: aplica cálculos, condiciones, bucles.
5. **Mostrar resultados**: usa `printf` o `println` con formato claro.
6. **Validar**: considera casos especiales (división entre cero, valores negativos, etc.).

---

## 4. Validación de entrada

Un buen programa maneja entradas incorrectas:

```java
Scanner sc = new Scanner(System.in);
int intentos = 0;
int nota = -1;

// Validar que la nota esté entre 0 y 100
do {
    System.out.print("Ingresa la nota (0-100): ");
    nota = sc.nextInt();
    if (nota < 0 || nota > 100) {
        System.out.println("Nota inválida. Intenta de nuevo.");
    }
    intentos++;
} while (nota < 0 || nota > 100);

System.out.println("Nota válida ingresada en " + intentos + " intento(s).");
```

---

## 5. Métodos simples (introducción)

Para organizar mejor el código, podemos dividirlo en métodos. Aunque los métodos se estudian a fondo en POO, aquí los usamos de forma estática:

```java
public class Calculadora {

    // Método que calcula el promedio de tres notas
    public static double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3.0;
    }

    // Método que clasifica una nota
    public static String clasificarNota(double nota) {
        if (nota >= 90) return "A";
        if (nota >= 80) return "B";
        if (nota >= 70) return "C";
        if (nota >= 60) return "D";
        return "F";
    }

    public static void main(String[] args) {
        double promedio = calcularPromedio(85, 90, 78);
        String letra    = clasificarNota(promedio);
        System.out.println("Promedio: " + promedio + " → " + letra);
    }
}
```

---

## 6. Patrón de programa completo

```java
import java.util.Scanner;

/**
 * Descripción del programa.
 * @author Tu Nombre
 */
public class ProgramaCompleto {

    public static void main(String[] args) {

        // 1. INICIALIZACIÓN
        Scanner sc = new Scanner(System.in);

        // 2. ENTRADA DE DATOS
        System.out.print("Ingresa X: ");
        int x = sc.nextInt();

        // 3. VALIDACIÓN
        if (x < 0) {
            System.out.println("Error: el valor debe ser positivo.");
            sc.close();
            return;   // termina el método main
        }

        // 4. PROCESAMIENTO
        int resultado = x * x;

        // 5. SALIDA
        System.out.println("El cuadrado de " + x + " es " + resultado);

        // 6. CIERRE
        sc.close();
    }
}
```

---

## Resumen del módulo

Este módulo integra todo lo aprendido. Un programa funcional básico en Java:
- Importa las clases necesarias (`Scanner`).
- Usa variables de tipos apropiados.
- Lee datos del usuario de forma interactiva.
- Procesa datos con operadores y estructuras de control.
- Valida entradas para evitar errores.
- Presenta resultados formateados claramente.
- Está bien comentado con Javadoc y comentarios internos.

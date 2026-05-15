# Módulo 02 — Estructura Básica de un Programa Java

## 1. El programa más simple: "Hola Mundo"

Todo estudiante de programación comienza aquí. Este es el programa Java más simple posible:

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("¡Hola, Mundo!");
    }
}
```

Analicemos cada componente en detalle.

---

## 2. Anatomía completa de un programa Java

```
 1  public class HolaMundo {
 2
 3      public static void main(String[] args) {
 4
 5          System.out.println("¡Hola, Mundo!");
 6
 7      }
 8  }
```

### Línea 1: Declaración de clase

```java
public class HolaMundo {
```

| Parte       | Significado                                                               |
| ----------- | ------------------------------------------------------------------------- |
| `public`    | Modificador de acceso: la clase es visible desde cualquier parte          |
| `class`     | Palabra clave que declara una clase                                       |
| `HolaMundo` | Nombre de la clase (debe coincidir exactamente con el nombre del archivo) |
| `{`         | Abre el cuerpo de la clase                                                |

> **Regla importante**: En Java, el nombre del archivo `.java` debe ser **idéntico** al nombre de la clase pública. Si la clase se llama `HolaMundo`, el archivo debe llamarse `HolaMundo.java`.

---

### Línea 3: El método main

```java
public static void main(String[] args) {
```

Este es el **punto de entrada** del programa. Cuando ejecutas un programa Java, la JVM busca exactamente este método para comenzar la ejecución.

| Parte           | Significado                                                             |
| --------------- | ----------------------------------------------------------------------- |
| `public`        | Accesible desde fuera de la clase (la JVM lo necesita)                  |
| `static`        | Pertenece a la clase, no a un objeto (la JVM lo llama sin crear objeto) |
| `void`          | No retorna ningún valor                                                 |
| `main`          | Nombre obligatorio del método de inicio                                 |
| `String[] args` | Arreglo de argumentos que puede recibir desde la línea de comandos      |

> Esta firma **debe escribirse exactamente así**. Cambiar cualquier palabra clave romperá el programa.

---

### Línea 5: Sentencia de impresión

```java
System.out.println("¡Hola, Mundo!");
```

| Parte             | Significado                                               |
| ----------------- | --------------------------------------------------------- |
| `System`          | Clase del sistema de Java                                 |
| `out`             | Objeto que representa la salida estándar (consola)        |
| `println`         | Método que imprime texto y agrega salto de línea al final |
| `"¡Hola, Mundo!"` | El texto a imprimir (entre comillas dobles)               |
| `;`               | Punto y coma: termina toda sentencia en Java              |

---

## 3. Reglas fundamentales de sintaxis

### 3.1 Sensibilidad a mayúsculas (Case Sensitivity)
Java distingue entre mayúsculas y minúsculas. Estas son **palabras distintas**:
```java
System  ≠  system  ≠  SYSTEM
main    ≠  Main    ≠  MAIN
```

### 3.2 Punto y coma
Cada **sentencia** debe terminar con `;`. Una sentencia es una instrucción completa.
```java
System.out.println("Correcto");   // ✅ con punto y coma
System.out.println("Error")       // ❌ falta punto y coma — error de compilación
```

### 3.3 Llaves de bloque
Las llaves `{}` definen **bloques de código**. Cada llave abierta `{` debe tener su correspondiente llave cerrada `}`.
```java
public class Ejemplo {       // llave 1 abre
    public static void main(String[] args) {   // llave 2 abre
        // código aquí
    }                        // llave 2 cierra
}                            // llave 1 cierra
```

### 3.4 Indentación
Java no requiere indentación para compilar, pero es una **buena práctica obligatoria**. La convención es usar 4 espacios por nivel de anidamiento.

---

## 4. Variantes de impresión en consola

```java
// println: imprime el texto y baja una línea
System.out.println("Línea 1");
System.out.println("Línea 2");
// Resultado:
// Línea 1
// Línea 2

// print: imprime sin bajar línea
System.out.print("Hola ");
System.out.print("Mundo");
// Resultado:
// Hola Mundo

// printf: impresión con formato (similar a C)
System.out.printf("Mi nombre es %s y tengo %d años.%n", "Ana", 20);
// Resultado:
// Mi nombre es Ana y tengo 20 años.
```

---

## 5. Secuencias de escape

Dentro de una cadena de texto, los caracteres especiales se escriben con `\`:

| Secuencia | Efecto                      |
| --------- | --------------------------- |
| `\n`      | Salto de línea              |
| `\t`      | Tabulación horizontal       |
| `\\`      | Barra invertida literal `\` |
| `\"`      | Comilla doble literal `"`   |
| `\'`      | Comilla simple literal `'`  |

```java
System.out.println("Primera línea\nSegunda línea");
System.out.println("Columna1\tColumna2\tColumna3");
System.out.println("Ella dijo: \"Hola\"");
```

---

## 6. Flujo completo: del código a la ejecución

```
1. Escribes el código en  HolaMundo.java
             ↓
2. Compilas:  javac HolaMundo.java
             ↓
3. Se genera: HolaMundo.class  (bytecode)
             ↓
4. Ejecutas:  java HolaMundo
             ↓
5. La JVM interpreta el bytecode
             ↓
6. Resultado en consola: ¡Hola, Mundo!
```

---

## 7. Errores comunes al comenzar

| Error                                                                                 | Causa                                          | Solución                                          |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | ------------------------------------------------- |
| `error: class HolaMundo is public, should be declared in a file named HolaMundo.java` | El nombre del archivo no coincide con la clase | Renombra el archivo para que coincida             |
| `error: ';' expected`                                                                 | Falta punto y coma en una sentencia            | Agrega `;` al final de la línea indicada          |
| `error: reached end of file while parsing`                                            | Falta una llave de cierre `}`                  | Verifica que las llaves estén emparejadas         |
| `Main method not found`                                                               | El método main no tiene la firma correcta      | Verifica `public static void main(String[] args)` |

---

## Resumen del módulo

- Todo programa Java vive dentro de una **clase**.
- La ejecución siempre inicia en el método **`main`**.
- Las sentencias terminan con **punto y coma**.
- El nombre del archivo debe coincidir con el nombre de la clase pública.
- Java es sensible a mayúsculas y minúsculas.
- El proceso es: escribir `.java` → compilar con `javac` → ejecutar con `java`.

# Módulo 03 — Variables y Tipos de Datos

## 1. ¿Qué es una variable?

Una **variable** es un espacio en memoria con un nombre que almacena un valor que puede cambiar durante la ejecución del programa.

```
 nombre       tipo      valor
   ↓            ↓         ↓
  edad   →  [ int  ]  →  [ 20 ]   ← espacio en memoria RAM
```

### Declaración y asignación

```java
// Declarar (reservar el espacio en memoria)
int edad;

// Asignar (guardar un valor en ese espacio)
edad = 20;

// Declarar y asignar en una sola línea (inicialización)
int edad = 20;
```

---

## 2. Tipos de datos primitivos

Java tiene **8 tipos primitivos** (almacenan valores directamente en memoria, no objetos):

### Tipos enteros

| Tipo    | Tamaño  | Rango                          | Uso típico                    |
| ------- | ------- | ------------------------------ | ----------------------------- |
| `byte`  | 8 bits  | -128 a 127                     | Datos pequeños, archivos      |
| `short` | 16 bits | -32,768 a 32,767               | Datos medianos                |
| `int`   | 32 bits | -2,147,483,648 a 2,147,483,647 | **El más usado para enteros** |
| `long`  | 64 bits | -9.2×10¹⁸ a 9.2×10¹⁸           | Números muy grandes           |

```java
byte  temperatura = 36;
short poblacion   = 30000;
int   distancia   = 1500000;
long  estrellasViaLactea = 300_000_000_000L;  // L al final indica long
```

> El guion bajo `_` en los números es solo visual (Java 7+). `1_000_000` es igual a `1000000`.

### Tipos decimales (punto flotante)

| Tipo     | Tamaño  | Precisión                  | Uso típico                         |
| -------- | ------- | -------------------------- | ---------------------------------- |
| `float`  | 32 bits | ~7 dígitos significativos  | Cuando se necesita ahorrar memoria |
| `double` | 64 bits | ~15 dígitos significativos | **El más usado para decimales**    |

```java
float  precio  = 9.99f;    // f al final indica float
double altura  = 1.7523;   // double es el tipo por defecto para decimales
```

### Tipo carácter

| Tipo   | Tamaño            | Valores                                     |
| ------ | ----------------- | ------------------------------------------- |
| `char` | 16 bits (Unicode) | Un solo carácter: letras, dígitos, símbolos |

```java
char letra    = 'A';       // Las comillas SIMPLES se usan para char
char digito   = '9';
char simbolo  = '@';
char unicode  = 'A';  // Código Unicode de 'A'
```

### Tipo booleano

| Tipo      | Tamaño       | Valores               |
| --------- | ------------ | --------------------- |
| `boolean` | 1 bit lógico | Solo `true` o `false` |

```java
boolean esEstudiante = true;
boolean aprobado     = false;
```

---

## 3. El tipo String (no es primitivo)

`String` es una **clase** (tipo referenciado), no un tipo primitivo, pero es tan fundamental que merece mención especial.

```java
String nombre    = "María";
String apellido  = "González";
String completo  = nombre + " " + apellido;  // concatenación con +
```

### Métodos útiles de String

```java
String texto = "Hola Mundo";

texto.length()           // 10 — longitud del texto
texto.toUpperCase()      // "HOLA MUNDO"
texto.toLowerCase()      // "hola mundo"
texto.charAt(0)          // 'H' — carácter en posición 0
texto.contains("Mundo")  // true
texto.replace("Mundo", "Java")  // "Hola Java"
texto.trim()             // elimina espacios al inicio y al final
texto.substring(0, 4)    // "Hola" — extrae parte del texto
```

---

## 4. Constantes: la palabra clave `final`

Una **constante** es un valor que no puede cambiar después de ser asignado.

```java
final double PI = 3.14159265;
final int DIAS_SEMANA = 7;
final String UNIVERSIDAD = "UNAH";

// PI = 3.0;  // ERROR: no se puede reasignar una constante
```

> Convención: las constantes se escriben en `MAYUSCULAS_CON_GUION_BAJO`.

---

## 5. Reglas para nombrar variables

### Reglas obligatorias (violarlas causa error de compilación):
- No puede empezar con un dígito: ❌ `1edad`, ✅ `edad1`
- No puede contener espacios: ❌ `mi variable`, ✅ `miVariable`
- No puede ser una palabra reservada: ❌ `int`, `class`, `public`, etc.

### Convención Java (camelCase):
```java
int edadEstudiante;          // ✅ camelCase
String nombreCompleto;       // ✅ empieza con minúscula
boolean estaMatriculado;     // ✅ verbos con "es/esta/tiene"
double salarioMensual;       // ✅ descriptivo
```

---

## 6. Conversión de tipos (Casting)

### Conversión implícita (Widening) — automática, de menor a mayor capacidad:
```java
int    entero = 100;
long   largo  = entero;    // int → long: automático
double doble  = entero;    // int → double: automático
```

### Conversión explícita (Narrowing) — manual, de mayor a menor capacidad:
```java
double precio = 9.99;
int    entero = (int) precio;   // 9 — se pierde la parte decimal

long   grande  = 1000000L;
int    pequeño = (int) grande;  // puede perder datos si el valor es muy grande
```

### Conversión de String a número:
```java
String  texto  = "42";
int     numero = Integer.parseInt(texto);    // String → int
double  decimal = Double.parseDouble("3.14"); // String → double
```

### Conversión de número a String:
```java
int    numero = 42;
String texto  = String.valueOf(numero);  // int → String
String texto2 = "" + numero;            // también funciona, pero menos legible
```

---

## 7. Ámbito de las variables (Scope)

El **ámbito** define desde dónde y hasta cuándo es accesible una variable.

```java
public class EjemploScope {
    static int variableDeClase = 10;   // visible en toda la clase

    public static void main(String[] args) {
        int variableLocal = 20;        // solo visible dentro de main

        if (true) {
            int variableDeBloque = 30; // solo visible dentro del if
            System.out.println(variableDeBloque);   // 
        }
        // System.out.println(variableDeBloque);  // ❌ ERROR: fuera de ámbito
        System.out.println(variableLocal);         // 
    }
}
```

---

## Resumen del módulo

| Tipo      | Ejemplo                  | Uso                              |
| --------- | ------------------------ | -------------------------------- |
| `int`     | `int edad = 20;`         | Números enteros (el más común)   |
| `double`  | `double precio = 9.99;`  | Números decimales (el más común) |
| `boolean` | `boolean activo = true;` | Valores verdadero/falso          |
| `char`    | `char letra = 'A';`      | Un solo carácter                 |
| `String`  | `String nombre = "Ana";` | Texto (clase, no primitivo)      |
| `long`    | `long monto = 5000000L;` | Enteros muy grandes              |
| `final`   | `final int MAX = 100;`   | Constantes inmutables            |

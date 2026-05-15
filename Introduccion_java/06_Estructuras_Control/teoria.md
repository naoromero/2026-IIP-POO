# Módulo 06 — Estructuras de Control

## 1. ¿Qué son las estructuras de control?

Las **estructuras de control** determinan el **flujo de ejecución** de un programa: qué instrucciones se ejecutan, cuántas veces y bajo qué condiciones.

Hay tres categorías:
1. **Selección**: `if`, `if-else`, `if-else if`, `switch` — eligen un camino
2. **Iteración**: `for`, `while`, `do-while` — repiten bloques
3. **Salto**: `break`, `continue`, `return` — modifican el flujo

---

## 2. Estructuras de selección

### 2.1 `if` simple

```java
if (condición) {
    // se ejecuta solo si la condición es true
}
```

```java
int nota = 75;
if (nota >= 60) {
    System.out.println("Aprobado");
}
```

### 2.2 `if-else`

```java
if (condición) {
    // se ejecuta si true
} else {
    // se ejecuta si false
}
```

```java
int nota = 55;
if (nota >= 60) {
    System.out.println("Aprobado");
} else {
    System.out.println("Reprobado");
}
```

### 2.3 `if-else if-else` (cadena de condiciones)

```java
int nota = 85;

if (nota >= 90) {
    System.out.println("Excelente (A)");
} else if (nota >= 80) {
    System.out.println("Muy bueno (B)");
} else if (nota >= 70) {
    System.out.println("Bueno (C)");
} else if (nota >= 60) {
    System.out.println("Suficiente (D)");
} else {
    System.out.println("Reprobado (F)");
}
```

> Las condiciones se evalúan en orden. En cuanto una es `true`, las demás se saltan.

### 2.4 `switch`

Útil cuando se compara una variable contra varios valores concretos:

```java
int dia = 3;

switch (dia) {
    case 1:
        System.out.println("Lunes");
        break;
    case 2:
        System.out.println("Martes");
        break;
    case 3:
        System.out.println("Miércoles");
        break;
    // ... más casos
    default:
        System.out.println("Día no válido");
}
```

> **`break`** es obligatorio al final de cada `case` (excepto si quieres "fall-through" intencional). Sin `break`, la ejecución continúa al siguiente `case`.

`switch` funciona con: `int`, `char`, `String`, `byte`, `short` y enums.

---

## 3. Estructuras de iteración (bucles)

### 3.1 `for` — cuando sabes cuántas veces iterar

```java
for (inicialización; condición; actualización) {
    // cuerpo del bucle
}
```

```java
// Imprimir los números del 1 al 5
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

Flujo del `for`:
1. Se ejecuta la **inicialización** una sola vez: `int i = 1`
2. Se verifica la **condición**: `i <= 5`
3. Si es `true`, se ejecuta el **cuerpo**
4. Se ejecuta la **actualización**: `i++`
5. Vuelve al paso 2

### 3.2 `while` — cuando no sabes cuántas veces iterar

```java
while (condición) {
    // se ejecuta mientras la condición sea true
}
```

```java
// Cuenta hasta que el usuario "acierte" (simulado)
int intentos = 0;
int max = 5;

while (intentos < max) {
    System.out.println("Intento #" + (intentos + 1));
    intentos++;
}
```

> **Importante**: el cuerpo puede no ejecutarse nunca si la condición inicial es `false`.

### 3.3 `do-while` — se ejecuta al menos una vez

```java
do {
    // se ejecuta al menos una vez
} while (condición);
```

```java
int numero = 10;

do {
    System.out.println("Valor: " + numero);
    numero--;
} while (numero > 0);
```

> La diferencia clave: el `do-while` evalúa la condición **al final**, por lo que siempre ejecuta el cuerpo al menos una vez.

---

## 4. Comparación: `for` vs `while` vs `do-while`

| Estructura | Condición | Cuándo usarla                              |
| ---------- | --------- | ------------------------------------------ |
| `for`      | Al inicio | Cuando conoces el número de iteraciones    |
| `while`    | Al inicio | Cuando no sabes cuántas veces iterar       |
| `do-while` | Al final  | Cuando necesitas ejecutar al menos una vez |

---

## 5. Instrucciones de control de flujo

### `break` — sale del bucle o switch inmediatamente

```java
for (int i = 1; i <= 10; i++) {
    if (i == 5) break;  // sale del for cuando i llega a 5
    System.out.println(i);
}
// Imprime: 1, 2, 3, 4
```

### `continue` — salta a la siguiente iteración

```java
for (int i = 1; i <= 10; i++) {
    if (i % 2 == 0) continue;  // salta los pares
    System.out.println(i);
}
// Imprime: 1, 3, 5, 7, 9
```

---

## 6. Bucles anidados

Un bucle dentro de otro:

```java
for (int fila = 1; fila <= 3; fila++) {
    for (int col = 1; col <= 3; col++) {
        System.out.print(fila + "," + col + "  ");
    }
    System.out.println();  // nueva línea al terminar cada fila
}
```

Salida:
```
1,1  1,2  1,3
2,1  2,2  2,3
3,1  3,2  3,3
```

---

## 7. Bucles infinitos y cómo evitarlos

Un bucle **infinito** se ejecuta sin terminar nunca. Causas comunes:

```java
// ❌ Bucle infinito: la condición siempre es true
while (true) {
    System.out.println("Esto nunca termina");
}

// ❌ Bucle infinito: el contador no se actualiza correctamente
int i = 0;
while (i < 5) {
    System.out.println(i);
    // i++ olvidado → i siempre es 0
}
```

Para evitarlos, verifica:
1. La condición eventualmente se hace `false`.
2. La variable del bucle se actualiza correctamente.
3. Existe un `break` en caso necesario.

---

## Resumen del módulo

| Estructura   | Cuándo usar                        |
| ------------ | ---------------------------------- |
| `if-else`    | Decisiones con dos caminos         |
| `if-else if` | Múltiples condiciones con rangos   |
| `switch`     | Comparar contra valores concretos  |
| `for`        | Número de iteraciones conocido     |
| `while`      | Número de iteraciones desconocido  |
| `do-while`   | Al menos una ejecución garantizada |
| `break`      | Salir del bucle antes de tiempo    |
| `continue`   | Saltar la iteración actual         |

# Módulo 04 — Operadores en Java

## 1. Operadores aritméticos

Realizan operaciones matemáticas básicas:

| Operador | Operación      | Ejemplo  | Resultado    |
| -------- | -------------- | -------- | ------------ |
| `+`      | Suma           | `5 + 3`  | `8`          |
| `-`      | Resta          | `10 - 4` | `6`          |
| `*`      | Multiplicación | `6 * 7`  | `42`         |
| `/`      | División       | `10 / 3` | `3` (entera) |
| `%`      | Módulo (resto) | `10 % 3` | `1`          |

### División entera vs. decimal

```java
int    a = 10, b = 3;
int    divEntera  = a / b;           // 3 (descarta el decimal)
double divDecimal = (double) a / b;  // 3.3333... (cast necesario)
int    resto      = a % b;           // 1 (el residuo de 10/3)
```

> El operador `%` (módulo) es muy útil para:
> - Verificar si un número es par: `n % 2 == 0`
> - Obtener el último dígito: `n % 10`
> - Limitar un valor a un rango: `n % maximo`

---

## 2. Operadores de asignación

| Operador | Equivalente a | Ejemplo  | Significado            |
| -------- | ------------- | -------- | ---------------------- |
| `=`      | —             | `x = 5`  | Asigna 5 a x           |
| `+=`     | `x = x + n`   | `x += 3` | Suma 3 a x             |
| `-=`     | `x = x - n`   | `x -= 2` | Resta 2 a x            |
| `*=`     | `x = x * n`   | `x *= 4` | Multiplica x por 4     |
| `/=`     | `x = x / n`   | `x /= 2` | Divide x entre 2       |
| `%=`     | `x = x % n`   | `x %= 3` | Asigna el resto de x/3 |

```java
int puntos = 100;
puntos += 50;   // puntos = 150
puntos -= 20;   // puntos = 130
puntos *= 2;    // puntos = 260
puntos /= 4;    // puntos = 65
```

---

## 3. Operadores de incremento y decremento

| Operador | Nombre     | Descripción      |
| -------- | ---------- | ---------------- |
| `++`     | Incremento | Suma 1 al valor  |
| `--`     | Decremento | Resta 1 al valor |

### Pre vs. Post

```java
int a = 5;

// POST-incremento: usa el valor ACTUAL, luego suma 1
int b = a++;   // b = 5, luego a = 6

// PRE-incremento: suma 1 PRIMERO, luego usa el nuevo valor
int c = ++a;   // a = 7, c = 7
```

---

## 4. Operadores relacionales (de comparación)

Comparan dos valores y retornan `boolean` (`true` o `false`):

| Operador | Significado   | Ejemplo  | Resultado |
| -------- | ------------- | -------- | --------- |
| `==`     | Igual a       | `5 == 5` | `true`    |
| `!=`     | Distinto de   | `5 != 3` | `true`    |
| `>`      | Mayor que     | `7 > 3`  | `true`    |
| `<`      | Menor que     | `2 < 8`  | `true`    |
| `>=`     | Mayor o igual | `5 >= 5` | `true`    |
| `<=`     | Menor o igual | `3 <= 2` | `false`   |

> **Advertencia**: Usa `==` para comparar primitivos. Para comparar objetos como `String`, usa `.equals()`:
> ```java
> String a = "Java";
> String b = "Java";
> a == b       // puede dar false (compara referencias)
> a.equals(b)  // true (compara contenido) ← usar siempre con String
> ```

---

## 5. Operadores lógicos

Combinan expresiones booleanas:

| Operador | Nombre     | Descripción                      |
| -------- | ---------- | -------------------------------- |
| `&&`     | AND lógico | `true` solo si ambas son `true`  |
| `\|\|`   | OR lógico  | `true` si al menos una es `true` |
| `!`      | NOT lógico | Invierte el valor booleano       |

```java
boolean esAdulto    = edad >= 18;
boolean tieneCarnet = true;

boolean puedeConducir = esAdulto && tieneCarnet;   // AND: las dos deben ser true
boolean puedeEntrar  = esAdulto || tieneCarnet;    // OR: basta con una
boolean esMenor      = !esAdulto;                  // NOT: invierte
```

### Tabla de verdad

| A     | B     | A && B | A \|\| B | !A    |
| ----- | ----- | ------ | -------- | ----- |
| true  | true  | true   | true     | false |
| true  | false | false  | true     | false |
| false | true  | false  | true     | true  |
| false | false | false  | false    | true  |

### Short-circuit evaluation
Java evalúa de izquierda a derecha y se detiene en cuanto conoce el resultado:
- En `&&`: si el primer operando es `false`, no evalúa el segundo.
- En `||`: si el primer operando es `true`, no evalúa el segundo.

---

## 6. Operador ternario

Es una forma compacta de un `if-else` simple:

```java
// Sintaxis: condición ? valorSiTrue : valorSiFalse
int   edad      = 20;
String acceso   = (edad >= 18) ? "Permitido" : "Denegado";

int   a = 15, b = 22;
int   mayor = (a > b) ? a : b;  // 22
```

---

## 7. Operadores de bits (nivel avanzado)

Operan sobre los bits individuales de los valores enteros:

| Operador | Descripción              |
| -------- | ------------------------ |
| `&`      | AND bit a bit            |
| `\|`     | OR bit a bit             |
| `^`      | XOR bit a bit            |
| `~`      | Complemento (NOT)        |
| `<<`     | Desplazamiento izquierda |
| `>>`     | Desplazamiento derecha   |

```java
int a = 5;  // 0101 en binario
int b = 3;  // 0011 en binario

System.out.println(a & b);   // 0001 = 1
System.out.println(a | b);   // 0111 = 7
System.out.println(a << 1);  // 1010 = 10 (equivale a multiplicar por 2)
System.out.println(a >> 1);  // 0010 = 2  (equivale a dividir entre 2)
```

---

## 8. Precedencia de operadores

Del mayor al menor (se evalúan primero los de mayor precedencia):

| Nivel         | Operadores                   |
| ------------- | ---------------------------- |
| 1 (más alto)  | `++`, `--`, `!`, `~`, (cast) |
| 2             | `*`, `/`, `%`                |
| 3             | `+`, `-`                     |
| 4             | `<<`, `>>`                   |
| 5             | `<`, `>`, `<=`, `>=`         |
| 6             | `==`, `!=`                   |
| 7             | `&`                          |
| 8             | `^`                          |
| 9             | `\|`                         |
| 10            | `&&`                         |
| 11            | `\|\|`                       |
| 12 (más bajo) | `=`, `+=`, `-=`, etc.        |

```java
// Sin paréntesis: se aplica la precedencia
int resultado = 2 + 3 * 4;    // 14 (no 20): primero * luego +

// Con paréntesis: controlas el orden
int resultado2 = (2 + 3) * 4; // 20
```

> **Regla práctica**: cuando tengas duda, usa paréntesis. Hacen el código más claro.

---

## Resumen del módulo

- `+`, `-`, `*`, `/`, `%` — operaciones matemáticas básicas.
- `+=`, `-=`, etc. — forma compacta de operar y asignar.
- `++`, `--` — incrementar o decrementar en 1 (pre vs post importa).
- `==`, `!=`, `>`, `<`, `>=`, `<=` — devuelven `boolean`.
- `&&`, `||`, `!` — combinar condiciones lógicas.
- `?:` — operador ternario para decisiones simples en una línea.
- Los paréntesis siempre aclaran y controlan la precedencia.

# Módulo 05 — Comentarios en Java

## 1. ¿Qué es un comentario?

Un **comentario** es texto en el código fuente que el compilador **ignora completamente**. No afecta la ejecución del programa. Su propósito es para los **humanos** que leen el código: explicar decisiones, documentar comportamiento no obvio o desactivar código temporalmente.

---

## 2. Tipos de comentarios en Java

### 2.1 Comentario de línea: `//`

Se usa para comentarios cortos en una sola línea. Todo lo que va después de `//` hasta el final de la línea es ignorado por el compilador.

```java
int edad = 20;   // edad del estudiante en años

// Esta línea completa es un comentario
System.out.println("Hola");  // comentario al final de una sentencia
```

### 2.2 Comentario de bloque: `/* ... */`

Se usa para comentarios que abarcan varias líneas. Todo lo que está entre `/*` y `*/` es ignorado.

```java
/*
 * Este bloque de comentarios puede ocupar
 * múltiples líneas. Es útil para explicaciones
 * largas o para deshabilitar temporalmente
 * un bloque de código.
 */
int total = precio * cantidad;
```

### 2.3 Comentario de documentación: `/** ... */`

Es una variante especial del comentario de bloque. La herramienta **Javadoc** los procesa para generar documentación HTML automáticamente. Se colocan antes de clases, métodos y campos.

```java
/**
 * Calcula el área de un círculo dado su radio.
 *
 * @param radio El radio del círculo en centímetros.
 * @return El área del círculo en cm².
 */
public static double calcularArea(double radio) {
    return Math.PI * radio * radio;
}
```

---

## 3. Etiquetas Javadoc más comunes

| Etiqueta                  | Uso                                           |
| ------------------------- | --------------------------------------------- |
| `@param nombre`           | Describe un parámetro del método              |
| `@return`                 | Describe el valor que retorna el método       |
| `@throws NombreExcepcion` | Describe qué excepción puede lanzar           |
| `@author`                 | Nombre del autor                              |
| `@version`                | Versión del código                            |
| `@see`                    | Referencia a otra clase o método relacionado  |
| `@since`                  | Versión desde la que existe esta clase/método |

---

## 4. Buenas prácticas de comentarios

### ✅ COMENTA el PORQUÉ, no el QUÉ

El código ya dice **qué** hace. El comentario debe explicar **por qué** lo hace de esa manera.

```java
// ❌ MAL: esto no agrega valor (el código ya lo dice)
int suma = a + b;  // suma a más b

// ✅ BIEN: explica una decisión no obvia
// Restamos 1 porque el índice de arrays inicia en 0
int ultimaPosicion = arreglo.length - 1;
```

### ✅ Comenta código temporalmente deshabilitado

```java
// Temporalmente deshabilitado hasta que se corrija el bug #142
// System.out.println("Debug: " + valor);
```

### ✅ Comenta fórmulas matemáticas complejas

```java
// Fórmula de interés compuesto: A = P(1 + r/n)^(nt)
double monto = principal * Math.pow(1 + tasaAnual / periodos, periodos * años);
```

### ❌ Evita comentarios que repiten el código

```java
// ❌ Innecesario
i++;  // incrementa i

// ❌ Innecesario
return resultado;  // retorna el resultado
```

### ❌ Evita comentarios desactualizados

Un comentario incorrecto es peor que ninguno. Si cambias el código, **actualiza el comentario**.

```java
// ❌ Engañoso: el código hace algo diferente a lo que dice el comentario
// Suma los dos números
int resultado = a - b;   // ← alguien cambió + por - pero no actualizó el comentario
```

---

## 5. Estilo de comentarios en Java (convención)

```java
/**
 * Descripción de la clase.
 *
 * @author Tu Nombre
 * @version 1.0
 */
public class MiClase {

    /** Descripción del campo (para campos públicos). */
    public static final int MAX_INTENTOS = 3;

    /**
     * Descripción del método.
     *
     * @param parametro descripción
     * @return descripción del retorno
     */
    public static int miMetodo(int parametro) {
        // comentario de lógica interna cuando sea necesario
        return parametro * 2;
    }
}
```

---

## 6. Comentarios TODO y FIXME

Es una convención de la industria usar etiquetas especiales en comentarios para marcar trabajo pendiente:

```java
// TODO: implementar validación de entrada
// FIXME: este cálculo falla cuando el denominador es 0
// HACK: solución temporal hasta que se migre la base de datos
// NOTE: el API externo puede tardar hasta 3 segundos
```

La mayoría de IDEs (IntelliJ, VS Code, Eclipse) resaltan automáticamente estas etiquetas y permiten listarlas.

---

## Resumen del módulo

| Tipo    | Sintaxis       | Uso                                         |
| ------- | -------------- | ------------------------------------------- |
| Línea   | `// texto`     | Comentarios cortos y rápidos                |
| Bloque  | `/* texto */`  | Explicaciones largas o código deshabilitado |
| Javadoc | `/** texto */` | Documentación formal de API                 |

**Regla de oro**: Escribe código que se explique solo con nombres descriptivos. Usa comentarios solo cuando el **por qué** no es evidente desde el código.

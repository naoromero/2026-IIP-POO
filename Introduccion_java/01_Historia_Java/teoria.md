# Módulo 01 — Historia y Contexto de Java

## 1. ¿Qué es Java?

Java es un lenguaje de programación de **propósito general**, orientado a objetos, de alto nivel y fuertemente tipado. Fue diseñado con el principio fundamental:

> **"Write Once, Run Anywhere"** (Escribe una vez, ejecuta en cualquier lugar)

Esto significa que un programa Java compilado puede ejecutarse en cualquier dispositivo que tenga instalada la Máquina Virtual de Java (JVM), sin necesidad de reescribir el código.

---

## 2. Origen: El Proyecto Green (1991)

Java nació en **Sun Microsystems** a cargo de un equipo liderado por **James Gosling**, junto con Mike Sheridan y Patrick Naughton. El proyecto original se llamó **"Green"** y su objetivo era crear un lenguaje para dispositivos electrónicos domésticos (televisores, reproductores de video, etc.).

El lenguaje se llamó inicialmente **"Oak"** (roble), en honor a un árbol que había frente a la oficina de Gosling. Sin embargo, ese nombre ya estaba registrado, por lo que buscaron uno nuevo: **Java**, inspirado en el café de la isla de Java, Indonesia — de ahí el famoso icono de la taza de café.

---

## 3. Lanzamiento público (1995)

En **1995**, Java fue lanzado públicamente por Sun Microsystems. Su momento de gloria llegó con la integración en navegadores web mediante los **Java Applets**, que permitían ejecutar código interactivo directamente en páginas web, algo revolucionario para la época.

---

## 4. Evolución cronológica

| Versión      | Año  | Hito principal                                             |
| ------------ | ---- | ---------------------------------------------------------- |
| Java 1.0     | 1996 | Primer lanzamiento oficial                                 |
| Java 1.1     | 1997 | Clases internas, JDBC                                      |
| Java 2 (1.2) | 1998 | Swing, Collections Framework                               |
| Java 5       | 2004 | Genéricos, anotaciones, autoboxing, for-each               |
| Java 6       | 2006 | Mejoras de rendimiento                                     |
| Java 7       | 2011 | try-with-resources, switch con Strings                     |
| Java 8       | 2014 | **Lambdas, Streams, Optional** (mayor cambio desde Java 5) |
| Java 11      | 2018 | Primera versión LTS post-Java 8                            |
| Java 17      | 2021 | LTS, sealed classes, pattern matching                      |
| Java 21      | 2023 | LTS actual, virtual threads, record patterns               |

> **LTS = Long-Term Support**: versiones con soporte extendido, recomendadas para producción.

---

## 5. Adquisición por Oracle

En **2010**, Oracle Corporation adquirió Sun Microsystems y con ello la propiedad de Java. Oracle continúa desarrollando el lenguaje y publica nuevas versiones cada **6 meses**.

---

## 6. El ecosistema Java: JDK, JRE y JVM

Para entender Java es fundamental conocer estos tres componentes:

```
┌─────────────────────────────────┐
│            JDK                  │  ← Herramientas para DESARROLLAR
│  ┌──────────────────────────┐   │
│  │          JRE             │   │  ← Entorno para EJECUTAR
│  │  ┌───────────────────┐   │   │
│  │  │       JVM         │   │   │  ← Máquina virtual que INTERPRETA
│  │  └───────────────────┘   │   │
│  └──────────────────────────┘   │
└─────────────────────────────────┘
```

- **JVM (Java Virtual Machine)**: Interpreta el bytecode y lo ejecuta en el sistema operativo. Es lo que hace que Java sea multiplataforma.
- **JRE (Java Runtime Environment)**: Incluye la JVM + bibliotecas estándar necesarias para ejecutar programas Java.
- **JDK (Java Development Kit)**: Incluye el JRE + compilador (`javac`) + herramientas de desarrollo.

---

## 7. ¿Cómo funciona la compilación en Java?

A diferencia de C o C++, Java no compila directamente a código máquina. El proceso es:

```
Código fuente (.java)
        ↓  javac (compilador)
    Bytecode (.class)
        ↓  JVM
  Código máquina nativo
```

1. El programador escribe código en un archivo `.java`.
2. El compilador `javac` lo convierte a **bytecode** (archivo `.class`), un lenguaje intermedio independiente de la plataforma.
3. La **JVM** interpreta el bytecode y lo ejecuta en el sistema operativo del usuario.

---

## 8. ¿Por qué aprender Java hoy?

- Es el lenguaje más usado en el **desarrollo de aplicaciones empresariales** (backend con Spring Boot).
- Es la base del desarrollo **Android** (aunque Kotlin es el preferido hoy, ambos corren en la misma JVM).
- Ampliamente usado en **Big Data** (Hadoop, Spark).
- Tiene una de las comunidades más grandes del mundo.
- Es exigido en muchas **ofertas laborales** a nivel global.
- Excelente para aprender **Programación Orientada a Objetos (POO)**.

---

## 9. Paradigmas que soporta Java

| Paradigma                 | Soporte                         |
| ------------------------- | ------------------------------- |
| Orientado a Objetos (POO) | Nativo — núcleo del lenguaje    |
| Imperativo / Procedural   | Sí                              |
| Funcional                 | Desde Java 8 (lambdas, streams) |
| Concurrente               | Sí (threads, concurrencia)      |

---

## Resumen del módulo

- Java nació en 1991 en Sun Microsystems, creado por James Gosling.
- Su filosofía es "Write Once, Run Anywhere" gracias a la JVM.
- Fue diseñado para dispositivos embebidos y luego adoptado para la web.
- Oracle lo adquirió en 2010 y lanza versiones cada 6 meses.
- El JDK contiene todo lo necesario para desarrollar y ejecutar programas Java.
- Java sigue siendo uno de los lenguajes más relevantes del mundo.

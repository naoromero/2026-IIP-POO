/**
 * EJEMPLO 01 — Estructuras de selección: if, if-else, if-else if, switch
 *
 * Demuestra el uso de todas las estructuras de decisión de Java
 * con ejemplos de casos reales universitarios.
 *
 * Para compilar: javac EstructurasSeleccion.java
 * Para ejecutar: java EstructurasSeleccion
 */
public class EstructurasSeleccion {

    public static void main(String[] args) {

        // =============================================
        // IF SIMPLE
        // =============================================
        System.out.println("=== IF SIMPLE ===");

        int creditos = 120;

        if (creditos >= 100) {
            System.out.println("El estudiante puede solicitar práctica profesional.");
        }

        // =============================================
        // IF - ELSE
        // =============================================
        System.out.println("\n=== IF - ELSE ===");

        double indice = 65.0;

        if (indice >= 70.0) {
            System.out.println("Índice: " + indice + " → APROBADO");
        } else {
            System.out.println("Índice: " + indice + " → REPROBADO (índice mínimo: 70.0)");
        }

        // =============================================
        // IF - ELSE IF - ELSE (clasificación por rango)
        // =============================================
        System.out.println("\n=== IF - ELSE IF - ELSE ===");

        double nota = 87.5;
        String letra;

        if (nota >= 90) {
            letra = "A (Excelente)";
        } else if (nota >= 80) {
            letra = "B (Muy bueno)";
        } else if (nota >= 70) {
            letra = "C (Bueno)";
        } else if (nota >= 60) {
            letra = "D (Suficiente)";
        } else {
            letra = "F (Reprobado)";
        }

        System.out.println("Nota: " + nota + " → " + letra);

        // =============================================
        // SWITCH CON ENTERO
        // =============================================
        System.out.println("\n=== SWITCH CON INT ===");

        int numeroDia = 3;
        String nombreDia;

        switch (numeroDia) {
            case 1:  nombreDia = "Lunes";     break;
            case 2:  nombreDia = "Martes";    break;
            case 3:  nombreDia = "Miércoles"; break;
            case 4:  nombreDia = "Jueves";    break;
            case 5:  nombreDia = "Viernes";   break;
            case 6:  nombreDia = "Sábado";    break;
            case 7:  nombreDia = "Domingo";   break;
            default: nombreDia = "Día inválido";
        }

        System.out.println("Día " + numeroDia + " = " + nombreDia);

        // =============================================
        // SWITCH CON STRING (Java 7+)
        // =============================================
        System.out.println("\n=== SWITCH CON STRING ===");

        String carrera = "Sistemas";
        String facultad;

        switch (carrera) {
            case "Sistemas":
            case "Industrial":
            case "Civil":
                facultad = "Facultad de Ingeniería";
                break;
            case "Medicina":
            case "Enfermería":
                facultad = "Facultad de Ciencias Médicas";
                break;
            case "Derecho":
                facultad = "Facultad de Ciencias Jurídicas";
                break;
            default:
                facultad = "Facultad no identificada";
        }

        System.out.println("Carrera: " + carrera + " → " + facultad);

        // =============================================
        // IF ANIDADO
        // =============================================
        System.out.println("\n=== IF ANIDADO ===");

        double gpa = 88.0;
        boolean tieneDeuda = false;
        int ciclosEstudiados = 4;

        if (gpa >= 80.0) {
            if (!tieneDeuda) {
                if (ciclosEstudiados >= 2) {
                    System.out.println("Cumple todos los requisitos para beca académica.");
                } else {
                    System.out.println("Necesita al menos 2 ciclos de estudio.");
                }
            } else {
                System.out.println("Debe regularizar su situación financiera primero.");
            }
        } else {
            System.out.println("El GPA mínimo para beca es 80.0.");
        }
    }
}

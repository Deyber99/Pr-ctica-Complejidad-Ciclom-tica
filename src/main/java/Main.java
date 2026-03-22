import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada de datos
        System.out.print("Nota examen: ");
        double examen = sc.nextDouble();
        System.out.print("Nota prácticas: ");
        double practicas = sc.nextDouble();
        System.out.print("Nota proyecto: ");
        double proyecto = sc.nextDouble();
        System.out.print("Asistencia (%): ");
        double asistencia = sc.nextDouble();

        // 1. Validación de notas
        if (examen < 0 || examen > 10 || practicas < 0 || practicas > 10 || proyecto < 0 || proyecto > 10) {
            System.out.println("Error: nota no válida");
        }
        // 2. Validación de asistencia
        else if (asistencia < 0 || asistencia > 100) {
            System.out.println("Error: asistencia no válida");
        }
        // 3. Verificación de asistencia mínima
        else if (asistencia < 75) {
            System.out.println("No apto por faltas");
        }
        // 4. Cálculo y resultado
        else {
            double notaFinal = (examen * 0.5) + (practicas * 0.3) + (proyecto * 0.2);

            if (notaFinal < 5) {
                System.out.println("Suspenso");
            } else if (notaFinal < 9) {
                System.out.println("Aprobado");
            } else {
                System.out.println("Sobresaliente");
            }
        }
        sc.close();
    }
}
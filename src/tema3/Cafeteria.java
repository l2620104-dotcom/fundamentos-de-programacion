package tema3;
import java.util.Scanner;

public class Cafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int cantidadClientes = 0;
        int calificacion;
        double sumaCalificaciones = 0;
        double promedio;
        int satisfechos = 0;
        int insatisfechos = 0;
        int calificacionMaxima = 0;

        // Validar cantidad > 0
        while (cantidadClientes <= 0) {
            System.out.print("Ingrese la cantidad de clientes a encuestar: ");
            cantidadClientes = sc.nextInt();
            if (cantidadClientes <= 0) {
                System.out.println("Error: debe ser un número entero mayor que cero.");
            }
        }

        // Ciclo for para cada cliente
        for (int i = 1; i <= cantidadClientes; i++) {
            System.out.print("Cliente " + i + ", ingrese su calificación (1 al 10): ");
            calificacion = sc.nextInt();

            // Ciclo while para validar rango 1-10
            while (calificacion < 1 || calificacion > 10) {
                System.out.print("Calificación no válida. Ingrese nuevamente (1-10): ");
                calificacion = sc.nextInt();
            }
            sumaCalificaciones += calificacion;
            if (calificacion >= 7) {
                satisfechos++;
            } else {
                insatisfechos++;
            }
            if (calificacion > calificacionMaxima) {
                calificacionMaxima = calificacion;
            }
        }
        promedio = sumaCalificaciones / cantidadClientes;
        String evaluacionServicio;
        if (promedio >= 8) {
            evaluacionServicio = "Excelente servicio";
        } else if (promedio >= 6) {
            evaluacionServicio = "Servicio aceptable";
        } else {
            evaluacionServicio = "Se requiere mejorar el servicio";
        }
        System.out.println("\n--- REPORTE DE EVALUACIÓN ---");
        System.out.println("Cantidad de clientes encuestados: " + cantidadClientes);
        System.out.println("Suma de calificaciones: " + (int)sumaCalificaciones);
        System.out.println("Promedio general: " + promedio);
        System.out.println("Clientes satisfechos (>=7): " + satisfechos);
        System.out.println("Clientes insatisfechos (<7): " + insatisfechos);
        System.out.println("Calificación más alta: " + calificacionMaxima);
        System.out.println("Evaluación general del servicio: " + evaluacionServicio);

    }
}
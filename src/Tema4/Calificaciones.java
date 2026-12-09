package Tema4;
import java.util.Scanner;
public class Calificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad;
        double suma = 0;
        System.out.println("Ingresa la cantidad  de alumnos: ");
        cantidad = sc.nextInt();
        while (cantidad <= 0) {
            System.out.println("Cantidad no valida");
            cantidad = sc.nextInt();
        }
        double[] calificaciones = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.println("La calificacion del alumno es: " + (i + 1) + "=");
            calificaciones[i] = sc.nextDouble();
        }
        double mayor = calificaciones[0];
        double menor = calificaciones[0];
        int aprobados = 0;
        int reprobados = 0;

        for (int i = 0; i < cantidad; i++) {
            suma += calificaciones[i];
            if (calificaciones[i] > mayor) {
                mayor = calificaciones[i];
            }
            if (calificaciones[i] < menor) {
                menor = calificaciones[i];
            }
            if (calificaciones[i] >= 70) {
                aprobados++;
            } else {
                reprobados++;
            }
        }
        double promedio = suma/cantidad;
        double Porcentaje= (aprobados*100) / cantidad;
            System.out.println("Promedio: " + promedio);
            System.out.println("Calificaciones mayores: " + mayor);
            System.out.println("Calificaciones menores: " + menor);
            System.out.println("Aprobados: " + aprobados);
            System.out.println("Reprobados: " + reprobados);
            System.out.println("Porcentaje: " + Porcentaje + "%");
        }
        }












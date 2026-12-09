package Practica4;
import java.util.Scanner;
public class Ejemplo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cali;
        double cali1;
        int contReprobados = 0;
        int contRegular = 0;
        int contExcelente = 0;
        int contCali=0;
        double suma=0;
        int aprobados;
        System.out.println("La cantidad de calificaciones que se van a registrar:");
        cali = sc.nextInt();
        while (cali <= 0) {
            System.out.println("Error. Ingrese una cantidad mayor a cero:");
            cali = sc.nextInt();
        }
        for (int i = 1; i <= cali; i++) {
            System.out.println("\nCalificacion " + i);
            cali1 = sc.nextDouble();

            while (cali1 < 0 || cali1 > 100) {
                System.out.println("Error. Ingrese una calificacion de 0 a 100:");
                cali1 = sc.nextDouble();
            }
            suma += cali1;

            if (cali1 < 60) {
                System.out.println("Reprobado");
                contReprobados++;
                contCali++;
            } else if (cali1 < 80) {
                System.out.println("Regular");
                contRegular++;
                contCali++;
            } else {
                System.out.println("Excelente");
                contExcelente++;
                contCali++;
            }
        }
        aprobados = contRegular + contExcelente;
        System.out.println("===RESULTADOS===");
        System.out.println("Alumnos aprobados: " + aprobados);
        System.out.println("Alumnos reprobados: " + contReprobados);
        System.out.println("Calificacion: " + suma);
    }
}
package tema2;/*Nombre: Cristian Chavarria Alvarado
fecha: 25/09/26
Proposito: introduccion a programar*/
import java.util.Scanner;
public class ca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String Nombre;
        int Cali;
        System.out.println("Escribe tu nombre: ");
        Nombre = sc.nextLine();
        System.out.println("Escribe tu calificacion: ");
        Cali = sc.nextInt();
        if (Cali >= 90) {
            System.out.println(Nombre + " Excelente");
        } else if (Cali >= 80) {
            System.out.println(Nombre + " Muy bien");
        } else if (Cali >= 70) {
            System.out.println(Nombre + " Bien");
        } else if (Cali >= 60) {
            System.out.println(Nombre + " Suficiente");
        } else if (Cali >= 0) {
            System.out.println(Nombre + " Reprobado");
        }
    }

    public static class Jubilacion {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            final int EDAD_JUBILACION=65;
            String nombre;
            int edad = 0;
            System.out.println("Escribe tu nombre: ");
            nombre = sc.nextLine(); //va a leer el resultado
            System.out.println("Escribe tu edad: ");
            edad = sc.nextInt();//cuando se ocupa int (en linea 8)

            //CONDICION SI
            if (edad>=EDAD_JUBILACION) { //variable si
                System.out.println(nombre + " tiene " + edad + " años y esta listo para jubilarse");//entonces
            } else if (edad>=EDAD_JUBILACION && edad<EDAD_JUBILACION){
                System.out.println(nombre + " es mayor de edad");
            }
            else{
                System.out.println(nombre + " tiene " + edad + " años y aun no se pude jubilar ");
                System.out.println( "Faltan: " +  (EDAD_JUBILACION-edad) + " años para jubilarse");
            }
        }//FINSI
    }
}
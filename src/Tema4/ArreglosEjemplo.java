package Tema4;
import java.util.Scanner;
public class ArreglosEjemplo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] calificaciones = new int[5]; //Arreglo variables
        int [] numeros = {10,20,30,40,50};  // Arreglo constantes
        System.out.println(numeros[0]);
        System.out.println(numeros[2]);
        numeros[1]=100;
        numeros[4]=200;
        System.out.println(numeros[1]);
        System.out.println(numeros[4]);
        System.out.println("Recorrido de arreglo con  for");
        for (int i = 0; i < numeros.length ; i++) { //tamaño del arreglo
            System.out.println(numeros[i]);
        }
        System.out.println("Recorrido de arreglo con foreach");
        for (int numero: numeros){
            System.out.println(numero);
        }
        System.out.println("Suma de un arreglo");
        int suma=0;
        for (int i = 0; i <numeros.length ; i++) {
            suma += numeros [i];
        }
        System.out.println(suma);
    }
}


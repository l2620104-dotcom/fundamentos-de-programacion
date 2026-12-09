package Tema5;
import java.util.Scanner;
public class MetodosParametros {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int op = 0, a,b;
        System.out.println("Ingresa una opcion \n 1)suma \n 2)resta" +
                "\n 3) multiplicacion \n 4)Division ");
        op = sc.nextInt();
        System.out.println("Ingresa valor para a: ");
        a = sc.nextInt();
        System.out.println("Ingresa valor de b: ");
        b = sc.nextInt();
        switch (op){
            case 1:
                suma(a,b);
                break;
            case 2:
                resta(a,b);
                break;
            case 3:
                multiplicacion(a,b);
                break;
            case 4:
                Division(a,b);
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }
    }
    public static void  suma(int a, int b){
        System.out.println("Suma = " + (a+b));
    }
    public static void  resta(int a, int b){
        System.out.println("Resta = " + (a-b));
    }
    public static void  multiplicacion(int a, int b){
        System.out.println("Multiplicacion = " + (a*b));
    }
    public static void  Division(int a, int b){
        System.out.println("Division = " + (a/b));
        if (b <= 0){
            System.out.println("Valor no valido");
        }
    }
}

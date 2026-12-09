package Tema5;
import java.util.Scanner;
public class MetodosRetorno {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        int op;
        int op1;
        do {
            System.out.println("Selecciona una opcion \n1)Cuadrado \n 2) Triangulo" +
                    "\n 3) Rectangulo \n 4) Circulo");
            op = sc.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Area = " + cuadrado());
                    break;
                case 2:
                    System.out.println("Area = " + Triangulo());
                    break;
                case 3:
                    System.out.println("Area = " + Rectangulo());
                    break;
                case 4:
                    System.out.println("Area = " + Circulo());
                    break;
            }
            System.out.println("Desea realizar otra operacion? 1)si 2)no");
            op1 = sc.nextInt();
        } while (op1 == 1);
        System.out.println("Gracias.");
    }

    public static double cuadrado() {
        double l = 0;
        System.out.println("Ingresa el valor de un lado: ");
        l = sc.nextDouble();
        return (l * l);
    }

    public static double Triangulo() {
        double l1 = 0;
        double l2 = 0;
        System.out.println("Ingresa el valor de la base: ");
        l1 = sc.nextDouble();
        System.out.println("Ingresa el vaor de la altura: ");
        l2 = sc.nextDouble();
        return ((l1 * l2) / 2);
    }

    public static double Rectangulo() {
        double l = 0;
        System.out.println("Ingresa el valor de un lado: ");
        l = sc.nextDouble();
        return (l * l);
    }

    public static double Circulo() {
        double l = 0;
        System.out.println("Ingresa el valor del radio: ");
        l = sc.nextDouble();
        return ((3.141516 * (l * l)));
    }
}

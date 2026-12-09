package tema3;

import java.util.Scanner;

public class EjemploFor {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int interaciones;
        System.out.println("Ingresa el numero de interaciones");
        interaciones = scanner.nextInt();
        for(int i = 1; i<=interaciones; i++){
            System.out.println(i);
        }
        System.out.println("Continua operacion");
    }
}

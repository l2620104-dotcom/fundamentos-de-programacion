package tema3;

import java.util.Scanner;

public class VentasDIas {
    static void main() {
        int numeroDias, acumuladorVentas = 0, ventaDia = 0, contadorDiasBuenos = 0, respuesta;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Ingresa el numero de dias");
            numeroDias = scanner.nextInt();
            for (int i = 1; i <= numeroDias; i++) { //fori == atajo
                System.out.println("Ingresa la venta del dia " + i);
                ventaDia = scanner.nextInt();
                acumuladorVentas += ventaDia;
                if (ventaDia >= 1000) {
                    contadorDiasBuenos++;
                }
                if (ventaDia <= 50000) {
                    break; //Rompe la condicion
                }
            }
            System.out.println("Dias Buenos = " + contadorDiasBuenos);
            System.out.println("acumuladorVentas = " + acumuladorVentas);
            System.out.println("Desea repetir la operacion? \n 1)si \n 2)no");
            respuesta = scanner.nextInt();
        } while (respuesta==1);
    }
}

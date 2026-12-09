package Tema5;
import java.util.Scanner;

public class CajeroAuto {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        String nom;
        double saldo;
        double retiro;

        System.out.println("Ingrese su nombre: ");
        nom = sc.nextLine();

        System.out.println("Saldo disponible en la cuenta: ");
        saldo = sc.nextDouble();

        System.out.println("Saldo que se desea retirar: ");
        retiro = sc.nextDouble();

        if (esRetiroValido(retiro, saldo)) {
            saldo = actualizarSaldo(saldo, retiro);
            mostrarComprobante(nom, retiro, saldo);
        } else {
            mostrarRechazo();
        }
    }
    public static boolean esRetiroValido(double retiro, double saldo) {
        if (retiro > 0 && retiro <= saldo && retiro % 50 == 0) {
            return true;
        } else {
            return false;
        }
    }
    public static double actualizarSaldo(double saldo, double retiro) {
        return saldo - retiro;
    }
    public static void mostrarComprobante(String nom, double retiro, double saldo) {
        System.out.println("\n--- COMPROBANTE ---");
        System.out.println("Cliente: " + nom);
        System.out.println("Cantidad retirada: " + retiro);
        System.out.println("Saldo restante: " + saldo);
        System.out.println("Gracias por usar el cajero");
    }
    public static void mostrarRechazo() {
        System.out.println("\nRetiro RECHAZADO");
        System.out.println("La cantidad debe ser mayor a 0, no superar su saldo y ser multiplo de 50");
    }
}

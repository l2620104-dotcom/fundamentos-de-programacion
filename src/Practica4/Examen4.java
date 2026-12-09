package Practica4;
import java.util.Scanner;
public class Examen4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int seleccion;
        int op;
        int repetir;
        int contBajo = 0;
        int contMedia = 0;
        int contAlta = 0;
        int productos = 0;
        double precio;
        double suma = 0;
        double promedio;
        do {
            System.out.println("\n=== MAQUINA EXPENDEDORA ===");
            System.out.println("1. Agua ($15)");
            System.out.println("2. Jugo ($22)");
            System.out.println("3. Galletas ($18)");
            System.out.println("4. Sandwich ($45)");
            System.out.println("5. Terminar compra");
            System.out.println("Seleccione un producto:");
            seleccion = sc.nextInt();
            while (seleccion < 1 || seleccion > 5) {
                System.out.println("Error. Seleccione del 1 al 5:");
                seleccion = sc.nextInt();
            }
            switch (seleccion) {
                case 1:
                    precio = 15;
                    suma += precio;
                    productos++;
                    break;
                case 2:
                    precio = 22;
                    suma += precio;
                    productos++;
                    break;
                case 3:
                    precio = 18;
                    suma += precio;
                    productos++;
                    break;
                case 4:
                    precio = 45;
                    suma += precio;
                    productos++;
                    break;
                default:
                    continue;
            }

            System.out.println("Producto agregado.");
            System.out.println("Precio: $" + precio);

        } while (seleccion != 5);

        if (productos > 0) {
            promedio = suma / productos;

            if (suma < 50) {
                System.out.println("COMPRA BAJA");
                contBajo++;
            } else if (suma <= 100) {
                System.out.println("COMPRA MEDIA");
                contMedia++;
            } else {
                System.out.println("COMPRA ALTA");
                contAlta++;
            }

            System.out.println("\n=== OPCIONES ===");
            System.out.println("1. Mostrar total de ventas");
            System.out.println("2. Mostrar promedio de ventas");
            System.out.println("3. Mostrar compras bajas, medias y altas");
            System.out.println("4. Salir");

            op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Total de ventas: $" + suma);
                    break;
                case 2:
                    System.out.println("Promedio por producto: $" + promedio);
                    break;
                case 3:
                    System.out.println("Compras bajas: " + contBajo);
                    System.out.println("Compras medias: " + contMedia);
                    System.out.println("Compras altas: " + contAlta);
                    break;
                case 4:
                    System.out.println("Gracias por utilizar el programa.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        } else {
            System.out.println("No se realizaron compras.");
        }
    }
}
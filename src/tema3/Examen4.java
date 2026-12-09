package tema3;
import java.util.Scanner;
public class Examen4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        int contAgua = 0;
        int contJugo = 0;
        int contGalletas = 0;
        int contSandwich = 0;
        int contBajo = 0;
        int contMedia = 0;
        int contAlta = 0;
        int suma =0;
        int din=0;
        int repetir=0;
        double contTotal=0;
        do {

            System.out.println("===Maquina expendedora===");
            System.out.println("Que desea comprar: ");
            System.out.println("1.Agua ($15)");
            System.out.println("2.Jugo ($22)");
            System.out.println("3.Galletas ($18)");
            System.out.println("4.Sandwich ($45)");
            op = sc.nextInt();
            switch (op) {
                case 1:
                    System.out.println("Usted selecciono una agua de $15");
                    contAgua++;
                    break;
                case 2:
                    System.out.println("Usted compro un jugo de $22");
                    contJugo++;
                    break;
                case 3:
                    System.out.println("Usted compro unas galletas de $18");
                    contGalletas++;
                    break;
                case 4:
                    System.out.println("Usted compro un sandwich de $45");
                    contSandwich++;
                    break;
                default:
                    System.out.println("Error. La opcion no existe.");
                    break;
            }
            suma+=op;
            if (op<50){
                System.out.println("Su compra es pequeña");
                contBajo++;
            }else if (op>=50 || op<100){
                System.out.println("Su compra es mediana");
            }else{
                System.out.println("Su compra es grande");
                contAlta++;
            }

                System.out.println("\nDeseas seleccionar otra compra?");
                System.out.println("1. Si");
                System.out.println("2. No");
                repetir = sc.nextInt();

            }while (repetir == 1) ;
        System.out.println("===Resultados===");
        System.out.println("Total recaudado: $" + suma);
        System.out.println("");
        }

    }


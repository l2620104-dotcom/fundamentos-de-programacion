package Tema4;
import java.util.Scanner;
public class Empresa {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[][] ventas = new double[3][5];
        double[] TotalSucursal = new double[3];
        double TotalEmpresa = 0;
        int mayorSucursal = 0;
        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas[i].length; j++) {
                System.out.println("Ingresa la venta de la sucursal 😍"
                        + (i + 1) + " y dia " + (j + 1));
                ventas[i][j] = entrada.nextDouble();
            }
        }
        System.out.println("=== VENTAS DE LA EMPRESA 😎😎🎶===");
        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas[i].length; j++) {
                System.out.print(ventas[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("=== TOTAL SUCURSAL ===");
        for (int i = 0; i < ventas.length; i++) {
            for (int j = 0; j < ventas[i].length; j++) {
                TotalSucursal[i] += ventas[i][j];
            }
            TotalEmpresa += TotalSucursal[i];

            System.out.println("Sucursal " + (i + 1) + ": "
                    + TotalSucursal[i]);
        }
        System.out.println("Total empresa: " + TotalEmpresa);

        for (int i = 0; i < TotalSucursal.length; i++) {
            if (TotalSucursal[i] > TotalSucursal[mayorSucursal]) {
                mayorSucursal = i;
            }
        }
        System.out.println("Sucursal con mayores ventas: "
                + (mayorSucursal + 1));
        System.out.println("=== PROMEDIO DE DIA ===");

        for (int i = 0; i < ventas[0].length; i++) {
            double sumaDia = 0;

            for (int j = 0; j < ventas.length; j++) {
                sumaDia += ventas[j][i];
            }
            double promedioDia = sumaDia / ventas.length;
            System.out.println("Dia " + (i + 1) + ": " + promedioDia);
        }
    }
}

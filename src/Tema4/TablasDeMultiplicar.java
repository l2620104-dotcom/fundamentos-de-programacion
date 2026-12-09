package Tema4;
import java.util.Scanner;
public class TablasDeMultiplicar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <=10 ; i++) {
            System.out.println("i = " + i);         //for anidado
            for (int j = 1; j <=10 ; j++) {
                for (int k = 1; k <=10 ; k++) {
                    System.out.println(i + "*" + j + "*" + k + "=" + (i * j * k));
                }

            }
        }
    }
}

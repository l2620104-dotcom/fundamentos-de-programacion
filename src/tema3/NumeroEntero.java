package tema3;
import java.util.Scanner;
public class NumeroEntero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=0;
        int sumaPares=0;
        int contDiv3=0;
        int sumaPrim=0;
        int contPrim=0;
        double promedioPrimos=0;
        while (n <= 0) {
            System.out.println("Ingresa un numero enter positivo");
            n = sc.nextInt();
            if (n<=0){
                System.out.println("Debe ser mayor que 0");
            }
        }
        System.out.println("Numeros Primos: ");
        for (int i = 1; i <= n ; i++) { // <= n, no < n
            if (i%2==0){
                sumaPares += i;
            }
            if(i%3==0){
                contDiv3++;
            }
            boolean esPrimo = true;
            if (i<2){
                esPrimo=false;
            } else {
                for (int j = 2; j <= Math.sqrt(i) ; j++) {
                    if(i%j==0){
                        esPrimo=false;
                        break;
                    }
                }
            }
            if(esPrimo){
                System.out.print(i+" ");
                sumaPrim +=i;
                contPrim++;
            }
        }
        if (contPrim>0){
            promedioPrimos=(double)sumaPrim/contPrim;
        }
        System.out.println("\n===RESULTADOS===");
        System.out.println("Suma de numeros pares: " + sumaPares);
        System.out.println("Cantidad divisibles entre 3: " + contDiv3);
        System.out.println("Cantidad de Primos: " + contPrim);
        System.out.println("Promedio de primos: " + promedioPrimos);
    }
}
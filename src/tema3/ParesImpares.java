package tema3;
import java.util.Scanner;
public class ParesImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int res;
        do{
            int numero=0;
            int sumaPares=0;
            int sumaImpares=0;
            int conPares=0;
            int contImpres=0;
            while(numero<=0){
                System.out.println("Ingresa un numero entero positivo: ");
                numero=sc.nextInt();
                if(numero<=0){
                    System.out.println("Debe ser mayor que 0");
                }
            }
            for (int i = 1; i < numero ; i++) {
                if (i % 2 == 0) {
                    sumaPares += i;
                    conPares++;
                }else{
                    sumaImpares+=i;
                    contImpres++;
                }
            }
            System.out.println("===RESULTADOS===");
            System.out.println("Suma de Pares: " + sumaPares);
            System.out.println("Cantidad Pares: " + conPares);
            System.out.println("Suma de Impares: " + sumaImpares);
            System.out.println("Cantidad Impares: " + contImpres);

            System.out.println("Desea volver a repetir el proceso? 1)si 2)no");
            res=sc.nextInt();
            }while (res==1);

        }
    }



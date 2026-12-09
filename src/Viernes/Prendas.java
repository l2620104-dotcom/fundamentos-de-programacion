import java.util.Scanner;
import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        int x = sc.nextInt();
        long f0 = 1;
        long f1 = n;
        if (x == 0) {
            System.out.println(f0);
            return;
        }
        if (x == 1) {
            System.out.println(f1);
            return;
        }
        long f = 0;
        for (int i = 2; i <= x; i++) {
            f = n * f1 + m * f0;
            f0 = f1;
            f1 = f;
        }
        System.out.println(f);
    }
}
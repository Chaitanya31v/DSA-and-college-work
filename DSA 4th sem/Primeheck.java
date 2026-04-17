import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        n = sc.nextInt();
        int count = 0;

        for (long i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                System.out.println("This no. is not prime");
                count++;
                break;
            }
        }

        if (count == 0) {
            System.out.println("The no. is prime");
        }

        sc.close();
    }
}
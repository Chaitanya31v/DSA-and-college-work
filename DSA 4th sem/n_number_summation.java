import java.util.Scanner;

public class n_number_summation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = 0;
        // for (int i = 0; i <= n ; i++) {
        //     sum += i;
        // }
        sum = (n * (n + 1))/2;
        System.out.println(sum);
    }
}

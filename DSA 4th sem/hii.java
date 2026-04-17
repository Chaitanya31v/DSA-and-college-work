import java.util.Scanner;

public class hii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int y = sc.nextInt();
        int[] arr = new int[y];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int k = 4;
        int max = 0;

        for (int i = 0; i < k; i++) {
            max += arr[i];
        }

        int x = k;
        for (int i = 0; i < arr.length - k; i++) {
            if (max/k < (max - arr[i] + arr[x])/k) {
                max = max - arr[i] + arr[x];
            }
            x++;
        }

        System.out.println(max);
    }
}
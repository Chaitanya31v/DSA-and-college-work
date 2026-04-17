import java.util.Scanner;

public class subarray_avg {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
       int x = sc.nextInt();
         int[] arr = new int[x];
         for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
         }
         for (int i = 0; i < arr.length - k; i++) {
            if (max/x < max - arr[i] + arr[x]) {
                max = max - arr[i] + arr[x];
            }
            x++;
        }
    }
}

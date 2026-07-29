import java.util.Scanner;

public class lc162 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] arr = new int[x];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // int y = 0;
        int start = 0;
        int end = 2;
        for (int i = 1; i < arr.length - 2; i++) {
            if (arr[start] < arr[i] && arr[end] < arr[i]) {
                System.out.println("Sol : " + i);
            }
            start++;
            end++;
        }
    }
}

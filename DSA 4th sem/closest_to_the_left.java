import java.util.Scanner;

public class closest_to_the_left {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] arr = new int[x];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int f = 0;
        int i = 0, j = x - 1,k=4;
        
        while (i <= j) {
            int mid = (i + j) / 2;
            if (arr[mid] == k) {
                System.out.println(i+1);
                f = 1;
                break;
            } else if (arr[mid] < k) {
                i = mid + 1;
            } else {
                j = mid - 1;
            }
        }
        
    }
}
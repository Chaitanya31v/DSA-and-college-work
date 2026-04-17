import java.util.Scanner;

public class normal_binary_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] arr = new int[x];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int f = 0;
        int i = 0, j = x - 1,k=5;
        
        while (i <= j) {
            int mid = (i + j) / 2;
            if (arr[mid] == k) {
                System.out.println("yess");
                f = 1;
                break;
            } else if (arr[mid] < k) {
                i = mid + 1;
            } else {
                j = mid - 1;
            }
        }
        if(f == 0){
            System.out.println("NO");
        }
    }
}
import java.util.Scanner;
public class lc162pt2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int x = sc.nextInt();
         int[] arr = new int[x];
         for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
         }
        int i = 0, j = arr.length-1;
        while(i <= j){
            int mid = (i + j)/2;
            if(arr[mid] > arr[mid + 1] && arr[mid] > arr[mid - 1]){

            }
        }
    }
}

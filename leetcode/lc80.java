import java.util.Scanner;

public class lc80 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        int[] arr = new int[x];
        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int i1 = 0;
        int j = 1;
        int flag;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i1] != arr[j]){
                i1++;
                j++;

            }
           
            else if(arr[i1] == arr[j]){
                flag = j;
                 while(arr[flag] != arr[i1]){
                    flag++;
                 }
                 i1 = flag;
                 j = flag + 1;

            }
        }
    }
}

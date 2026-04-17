import java.util.Scanner;

public class singleNumber {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter");
        int x = sc.nextInt();

        int[] arr = new int[x];
        
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int min = arr[0];
        int gcd,xor;
        int ans=0;
        for (int i = 1; i < arr.length; i++) {
            if(max < arr[i]){
                max = arr[i];
            }
            if(min > arr[i]){
                min = arr[i];
            }
               
        }
        for (int i = 0; i < arr.length; i++) {
            ans^=arr[i];
        }
        System.out.println(ans);
        System.out.println(max);
        System.out.println(min);
    }
}


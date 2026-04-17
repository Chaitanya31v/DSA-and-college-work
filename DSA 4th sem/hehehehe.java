import java.util.Scanner;

public class hehehehe {
    public static void main(String[] args) {
        int[] arr = {1,4,8,-20,16,-2,8,4};
        int sum = 0;
        int max = 0;
         Scanner sc = new Scanner(System.in);

       for(int i = 0 ; i <= arr.length; i++){
        sum += arr[i];
        if(sum <= 0){
            sum = 0;
        }
        else if(sum > 0){
            
        }
       }
System.out.println(sum);
    }
}

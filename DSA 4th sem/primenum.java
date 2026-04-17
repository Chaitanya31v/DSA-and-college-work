import java.util.Scanner;

public class primenum {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("enter N");
       int x = sc.nextInt();
       int count = 0;

        System.out.print("2");
       

       for(int i = 2 ; i <= x; i++){
        for (int j = 2; j <= i; j++) {
            
            if(i%j == 0){
                count++;
            }
        }
        if(count == 1){
                System.out.print(","+i);
            }
         count = 0;
       }
    }
}


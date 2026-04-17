import java.util.Scanner;

public class divideee {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
       int x = sc.nextInt();
int count = 0;
       for (int i = 0; x != 1; i++) {
        
        count ++;
        if (x % 2 == 0) {
           x = x/2; 
           System.out.print(x+",");
        }
        else{
           x =  3 * x + 1;
           System.out.print(x+",");
        }
       }
       System.out.println("\n"+count);
    }
}

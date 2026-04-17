import java.util.Scanner;

public class primeeee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("enter N");
       int x = sc.nextInt();
       int count = 0;

       if(x % 2 == 0)
        count++;

       for(int i = 3 ; i < x ; i++){
        if(x % i == 0){
            count ++;
            count += 2;
        }
       }
       if (count > 0){
            System.out.println(x+" is NOT prime");
        }
        else{
            System.out.println(x+" is prime");
        }
    }
}

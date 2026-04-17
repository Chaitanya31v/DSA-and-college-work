import java.util.Scanner;

public class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("enter password");
       int password = 1999;
       boolean x = false;
       while(x == false){
        int num = sc.nextInt();
        if(password==num){
            x = true;
            System.out.println("Correct");
        }
        else{
            System.out.println("Wrong");
        }
       }
    }
}

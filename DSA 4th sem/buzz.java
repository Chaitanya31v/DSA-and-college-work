import java.util.Scanner;

public class buzz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        boolean three = false;
        boolean five = false;
        boolean seven =  false;

        if(n % 3 == 0)
            three = true;

        if(n % 5 == 0)
            five = true;

        if(n % 7 == 0)
            seven = true;

        if (three == true)
            System.out.println("fizz");
        if(five == true)
            System.out.println("buzz");
        if(seven == true)
            System.out.println("fizz1");

        if(three == true && five == true)
            System.out.println("fizz & buzz");
        if(five == true && seven == true)
            System.out.println("buzz & fizz1");
        if(seven == true && three == true)
            System.out.println("fizz1 && fizz");

        if(three == true && five == true && five == true)
            System.out.println("fizz, buzz & fizz1");

        if(three == false && five == false && seven == false)
            System.out.println("invalid");
    }
}

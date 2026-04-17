import java.util.Scanner;

public class equation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();
        int i = 0, j = (int)1e10;
        int mid = 0;
        while(i<=j){
            mid = (i + j)/2;
            if( (mid*mid + Math.sqrt(mid)) == c){
                i = mid + 1;
            }
            else{
                mid = j - 1;
            }
            
        }
        System.out.println(mid);
    }
}

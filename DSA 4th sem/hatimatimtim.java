import java.util.Scanner;

public class hatimatimtim {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();

        int[] arr1 = new int[x];
        int[] arr2 = new int[y];
//.................................................................
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }
//...............................................................
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }
//...............................................................
        for (int j = 0; j < y; j++) {
            int f = 0;
        int i = 0, joe = x - 1;
        
        while (i < joe) {
            int mid = (i + joe) / 2;
            if (arr1[mid] == arr2[j]) {
                System.out.println("YES");
                f = 1;
                break;
            } else if (arr1[mid] < arr2[j]) {
                mid = joe + 1;
            } else {
                mid = i - 1;
            }
        }
        if(f == 0){
            System.out.println("NO");
        }
        }
        
    }
}

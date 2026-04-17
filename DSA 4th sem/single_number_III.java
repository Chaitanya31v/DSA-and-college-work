import java.util.Scanner;

public class single_number_III {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int xor = 0;
        int[] arr = new int[x];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("2 nums");
        int a = sc.nextInt();
        int b = sc.nextInt();

        for (int i = a; i <= b; i++) {
            i
                xor = arr[i] ^ arr[i+1];
        }
        System.out.println("xor : "+xor);
    }
}

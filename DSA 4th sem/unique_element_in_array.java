import java.util.Scanner;

public class unique_element_in_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        int[] arr = new int[x];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int uniq = arr[0];

        for (int i = 1; i < arr.length; i++) {
           uniq = uniq ^ arr[i];
        }
        System.out.println(uniq);
    }
}

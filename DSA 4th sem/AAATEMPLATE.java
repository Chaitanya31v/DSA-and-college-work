import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class AAATEMPLATE {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();

        int[] arr1 = new int[x];

        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }

        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8));

        Solution sol = new Solution();
        int[] arr = { 1, 7, 3, 6, 5, 6 };
        sol.pivotIndex(arr);

    }
}

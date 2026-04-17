import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class max_sum_subarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,5,3,5,6,9,9,5,3,3));
        int sindx = 1;
        int eindx = k;
        int max = 0;
        for (int i = 0; i < k; i++) {
            max += list.get(i);
        }

        int temp = max;

        for (int i = 0; i < list.size(); i++) {
            temp += list.get(eindx);
            temp -= list.get(sindx);
            if(temp > max){
                max = temp;
            }
        }
        System.out.println(max);
        
    }
}

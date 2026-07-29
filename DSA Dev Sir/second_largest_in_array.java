public class second_largest_in_array {
    public static void main(String[] args) {
        int[] arr = new int[] { 10,5,10 };
        int max = arr[0];
        int secmax = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != max) {
                if (secmax < arr[i]) {
                    secmax = arr[i];
                }
            }
        }
        if (max == secmax) {
            System.out.println("-1");
        } else
            System.out.println(secmax);
//----------------------------------------------------------------------
        max = Integer.MIN_VALUE;    // assign it -ve infinity
        secmax = Integer.MIN_VALUE;  // assign it -ve infinity

        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                secmax = max;
                max = arr[i];
            }
            if (arr[i] > secmax) {
                secmax = arr[i];
            }
        }
            System.out.println(secmax);

    }
}
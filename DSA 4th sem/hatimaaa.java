class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] arr = new int[n + m];
        for (int i = 0; i < arr.length; i++) {
            if (i < m) {
                arr[i] = nums1[i];
            }
            if (i >= m) {
                arr[i] = nums2[i-m];
            }
        }
       for (int i = 0; i < arr.length - 1; i++) {
    for (int j = 0; j < arr.length - 1 - i; j++) {
        if (arr[j] > arr[j + 1]) {
            // swap
            int temp = arr[j];
            arr[j] = arr[j + 1];
            arr[j + 1] = temp;
        }
    }
}

    }
}

public class hatimaaa {
    public static void main(String[] args) {
        Solution obj = new Solution();  

        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;

        int[] nums2 = {2, 5, 6};
        int n = 3;

        obj.merge(nums1, m, nums2, n);

        
        for (int num : nums1) {
            System.out.print(num + " ");
    }
    }}
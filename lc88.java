class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int x = 0 ;
        for (int i = m; i < nums1.length; i++) {
            nums1[i] = nums2[x];
            x++;
        }


            for (int j = 0; j < nums1.length; j++) {
                for (int j2 = j+1; j2 < nums1.length; j2++) {
                    if(nums1[j] > nums1[j2]){
                        int temp = nums1[j];
                        nums1[j] = nums1[j2];
                        nums1[j2] = temp;
                    }
                }
            }
           for (int i = 0; i < nums1.length; i++) {
            System.out.print(nums1[i]);
           }
        
    }
}

public class lc88 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr1 = {3,2,1,0,0,0,0};
        int[] arr2 = {8,7,6,5};
        sol.merge(arr1, 7, arr2, 4);
    }
}

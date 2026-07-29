class Solution {
     public void reverse(int a, int b,int[] nums){
        
           while(a<b) {
              int temp = nums[a];
            nums[a] = nums[b];
            nums[b] = temp;
            a++;
            b--;
           }
        }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        reverse(n-k, n-1, nums);
        reverse(0, n-1-k, nums);
        reverse(0, n-1, nums);

        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]);
        }
    }
}
public class lc189 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {1,2,3,4,5,6,7};
        sol.rotate(arr, 3);
    }
}
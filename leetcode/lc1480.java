class Solution {
    public int[] runningSum(int[] nums) {
        int temp = 0;
        for (int i = 0; i < nums.length; i++) {
            temp += nums[i];
            nums[i] = temp;
        }
        System.out.println(temp);
        return nums;
    }
}

public class lc1480{
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {1,2,3,4,5,6,7,7};
        sol.runningSum(arr);       
    }
}
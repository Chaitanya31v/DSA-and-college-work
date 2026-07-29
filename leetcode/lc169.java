class Solution {
    public int majorityElement(int[] nums) {
         for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if(nums[j] < nums[i]){
                    int temp = nums [i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        return nums[((nums.length)/2)+1];
    }
}

public class lc169 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {1,2,3,4,3,3,3,3,2,1};
        sol.majorityElement(arr);
    }
}

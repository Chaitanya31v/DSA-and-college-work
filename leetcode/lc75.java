class Solution {
    public void sortColors(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if(nums[j] < nums[i]){
                    int temp = nums [i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        
    }
}

public class lc75 {
    public static void main(String[] args) {
        Solution sol = new Solution();
       int[] arr = {1,2,0};
       sol.sortColors(arr);
    }
}

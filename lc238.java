class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length]; 
        int temp = 1;

        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0)
            temp *= nums[i];
        }

        for (int i = 0; i < ans.length; i++) {
            if(nums[i] != 0){
                
                ans[i] = (temp/nums[i]);
            }
            else{
                ans[i] = 0;
            }
            
            
        }
        
        return ans;
    }
}

public class lc238 {
    public static void main(String[] args) {
         Solution sol = new Solution();
        int[] arr = {1,2,3,4};
    }
}

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans = new int[nums.length]; 
        int temp = 1;
        int count = 0;
        boolean flag = false;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
            temp *= nums[i];
            }
            if(nums[i] == 0){
                flag = true;
                count++;
            }
        }
        if(flag == false){
        for (int i = 0; i < ans.length; i++) {
                ans[i] = (temp/nums[i]);
            }
        }

            else if(count == 1){
                for (int i = 0; i < ans.length; i++) {
                    if(nums[i] != 0){
                        ans[i] = 0;
                    }
                    else{
                        ans[i] = temp;
                    }
                }
            }
        
            else{
                for (int i = 0; i < ans.length; i++) {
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

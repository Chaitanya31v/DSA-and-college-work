class Solution {
    
    public int pivotIndex(int[] nums) {
        int temp = 0;
        for (int i = 0; i < nums.length; i++) {
            temp += nums[i];
        }

        int leftsum = 0;
        for (int i = 0; i < nums.length; i++) {
            
            if(leftsum == temp - leftsum - nums[i]){
                return i;
            }
            leftsum += nums[i];
        }
       return -1;
        
}
}

public class lc724 {
   public static void main(String[] args) {
    Solution sol = new Solution();
    int[] arr = {1,7,3,6,5,6};
    System.out.print(sol.pivotIndex(arr));
   }
}

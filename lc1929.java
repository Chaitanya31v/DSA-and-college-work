class Solution {
    public int[] getConcatenation(int[] nums) {

        int[] ans = new int[2*(nums.length)];
        int x = 0;
        for (int i = 0; i < ans.length; i++) {
            ans[i] = nums[x];
            x++;
            if(x == nums.length){
                x = 0;
            }
        }
        return ans;
    }
}

public class lc1929 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {1,2,3,4};
        
    }
}

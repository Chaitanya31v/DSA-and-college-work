class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[n*2];
        int x = n;
        int y = 0;
        for (int i = 0; i < ans.length; i++) {
            if(i%2 == 0){
                ans[i] = nums[y];
                y++;
            }
            else{
                ans[i] = nums[x];
                x++;
            }
        }
        // for (int i = 0; i < ans.length; i++) {
        //     System.out.print(ans[i]);
        // }
        return ans;
    }
}

public class lc1470 {
    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] arr = {1,2,3,4,5,6};
        sol.shuffle(arr, 3);
    }
}

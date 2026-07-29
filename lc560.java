class Solution {
    public int subarraySum(int[] nums, int k) {
        int temp = 0;
        int count = 0;

     for (int i = 0; i < nums.length; i++) {
        temp = nums[i];
        for (int j = i+1; j < nums.length; j++) {
            if(temp == k){
                count++;
            }
                temp += nums[j];
        }
     
    }
    return count;
    }
    
public class lc560 {
    public static void main(String[] args) {
        
    }
}

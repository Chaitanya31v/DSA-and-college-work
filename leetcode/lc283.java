class Solution {
    public void moveZeroes(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == 0){
                count++;
            }
        }

int x = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
                nums[x] = nums[i];
                x++;
            }
        }
for (int i = nums.length - count -1; i < nums.length ; i++) {
    nums[i] = 0;
}

    }
}

public class lc283 {
    public static void main(String[] args) {
        
    }
}

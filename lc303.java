class NumArray {
int []nums;

    public NumArray(int[] nums) {
        this.nums = nums;
        int temp = 0;
        for (int i = 0; i < nums.length; i++) {
            temp += nums[i];
            nums[i] = temp;
        }
    }
    
    public int sumRange(int left, int right) {
        if(left == 0){
            return nums[right];
        }
        return nums[right] - nums[left - 1];
    }
}


public class lc303 {
    public static void main(String[] args) {
        
    }
}

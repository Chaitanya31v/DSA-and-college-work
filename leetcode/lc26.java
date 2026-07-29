class Solution {
    public int removeDuplicates(int[] nums) {
        int[] expectedNums = new int[nums.length];
        int count = 0;
        int temp = 0;

        for (int i = temp; i < nums.length; i++) {
            for (int j = i; j < nums.length; j++) {
                if (nums[i] != nums[j]) {
                    expectedNums[i] = nums[j];
                    temp = j;
                    break;
                }
            }
        }

        for (int j = 0; j < expectedNums.length; j++) {
            System.out.print(expectedNums[j]);
        }

        return 0;

    }

    public class lc26 {
        public static void main(String[] args) {
            Solution s = new Solution();
            int[] nums = { 1, 1, 1, 2, 3, 4, 4, 5, 6, 6, 7, 7 };
            s.removeDuplicates(nums);
        }
    }
}
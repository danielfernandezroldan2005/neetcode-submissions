class Solution {
    public int[] getConcatenation(int[] nums) {
        if(nums.length >= 1) {
            for(int i = 0; i < nums.length; i++) {
                if(nums[i] < 1 || nums[i] > 1000) {
                    return null;
                }
            }

            int[] ans = new int[nums.length * 2];

            System.arraycopy(nums, 0, ans, 0, nums.length);

            System.arraycopy(nums, 0, ans, nums.length, nums.length);

            return ans;
        }
        
        return null;
    }
}
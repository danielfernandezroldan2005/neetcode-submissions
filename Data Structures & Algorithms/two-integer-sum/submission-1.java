class Solution {
    public int[] twoSum(int[] nums, int target) {
        if(!isValid(nums, target)) return null;

        int numI = 0;
        int[] sol = new int[2];

        for(int i = 0; i < nums.length; i++) {
            numI = nums[i];

            for(int j = i + 1; j < nums.length; j++) {
                if(numI + nums[j] == target) {
                    sol[0] = i;
                    sol[1] = j;
                    return sol;
                }
            }
        }

        return null;
    }

    public boolean isValid(int[] nums, int target) {
        if(nums.length < 2 || nums.length > 1000) {
            return false;
        }

        for(int i = 0; i < nums.length; i++) {
            if(nums[i] < -10000000 ||nums[i] > 10000000) {
                return false;
            }
        }

        if(target < -10000000 || target > 10000000) {
            return false;
        }

        return true;
    }

    
}

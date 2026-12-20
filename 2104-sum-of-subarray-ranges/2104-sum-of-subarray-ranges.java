class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long result = 0;
        for(int i = 0; i < n - 1; i++){
            int max = nums[i];
            int min = nums[i];
            for(int j = i + 1; j < n; j++){
                max = Math.max(nums[j], max);
                min = Math.min(nums[j], min);
                result += (long) max - min;
            }
        }
        return result;
    }
}
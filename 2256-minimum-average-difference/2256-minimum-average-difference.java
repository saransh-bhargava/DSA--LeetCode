class Solution {
    public int minimumAverageDifference(int[] nums) {
        long totalMin = Long.MAX_VALUE;
        int n = nums.length;
        int minIdx = 0;

        long totalSum = 0;

        for(int val : nums){
            totalSum += val;
        }

        long currSum = 0;
        for(int i = 0 ; i < n; i++){
            currSum += nums[i];
            long currMin = (i < n - 1) ? Math.abs((currSum / (i + 1)) - ((totalSum - currSum ) / (n - i - 1))) : Math.abs(currSum / (i + 1));
            if(currMin < totalMin){
                totalMin = currMin;
                minIdx = i;
            }
        }
        return minIdx;
    }
}

// ((totalSum - currSum ) / (n - i - 1))
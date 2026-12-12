class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int max1 = Integer.MIN_VALUE,max2 = Integer.MIN_VALUE,max3 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE,min2 = Integer.MAX_VALUE;

        for(int val : nums){
            if(val >= max1){
                max3 = max2;
                max2 = max1;
                max1 = val;
            }else if(val >= max2){
                max3 = max2;
                max2 = val;
            }else if(val > max3){
                max3 = val;
            }

            if(val <= min1){
                min2 = min1;
                min1 = val;
            }else if(val < min2){
                min2 = val;
            }
        }

        long gMax1 = (long) max1 * (long) max2 * (long) 100000;
        long gMax2 = (long) min1 * (long) min2 * (long) 100000;
        long gMax3 = (max1 != 0) ? (long) min1 * (-100000) * (long) max1 : 0;
        long result = Math.max(gMax1 , Math.max(gMax2, gMax3));
        return result;
    }
}
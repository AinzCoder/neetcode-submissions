class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int Max = nums[0];
        int Min = nums[0];
        int curMax = 0;
        int curMin = 0;
        int total = 0;

        for(int num: nums){
            curMax = Math.max(curMax + num, num);
            curMin = Math.min(curMin + num, num);
            total += num;
            Max = Math.max(Max, curMax);
            Min = Math.min(Min, curMin);
        }
        return Max > 0 ? Math.max(Max, total - Min) : Max;
    }
}
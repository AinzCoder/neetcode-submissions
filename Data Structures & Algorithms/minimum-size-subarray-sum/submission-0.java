class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int widSum = 0;
        int minLen = Integer.MAX_VALUE;
        int left = 0;

        for(int right=0;right<nums.length;right++){
            widSum += nums[right];

            while(widSum >= target){
                minLen = Math.min(minLen, right - left + 1);
                widSum -= nums[left];
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? 0: minLen;
    }
}
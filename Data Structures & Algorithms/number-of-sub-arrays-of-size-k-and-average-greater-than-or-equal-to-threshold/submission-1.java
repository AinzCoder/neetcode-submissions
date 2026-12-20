class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int widSum = 0;
        int count = 0;
        for(int left=0;left<k;left++){
            widSum += arr[left];
        }

        if((widSum) >= threshold * k){
            count++;
        }

        for(int right=k;right<arr.length;right++){
            widSum += arr[right] - arr[right - k];
            if((widSum) >= threshold * k){
                count++;
            }
        }
        return count;
    }
}
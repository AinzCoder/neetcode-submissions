class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        // int widSum = 0;
        // int count = 0;
        // for(int left=0;left<k;left++){
        //     widSum += arr[left];
        // }

        // if((widSum) >= threshold * k){
        //     count++;
        // }

        // for(int right=k;right<arr.length;right++){
        //     widSum += arr[right] - arr[right - k];
        //     // multipling k on both sides
        //     if((widSum) >= threshold * k){
        //         count++;
        //     }
        // }
        // return count;

        int widSum = 0;
        int count =0;
        int target = threshold * k;

        for(int right = 0;right < arr.length;right++){
            widSum += arr[right];
            if(right >= k-1){
                if(widSum >= target){
                    count++;
                }
                // why -1 because right - k gives in -ves so +1 makes it +ve
                widSum -= arr[right - k + 1];
            }
        }
        return count;
    }
}
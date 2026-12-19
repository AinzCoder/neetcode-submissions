class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        // var set = new HashSet<Integer>();
        // int left = 0;

        // for(int right=0;right<nums.length;right++){
        //     if(right - left > k){
        //         set.remove(nums[left]);
        //         left++;
        //     }
        //     if(set.contains(nums[right])){
        //         return true;
        //     }
        //     set.add(nums[right]);
        // }
        // return false;

        // Map<Integer, Integer> map = new HashMap<>();

        // for(int i=0;i<nums.length;i++){
        //     if(map.containsKey(nums[i]) && i - map.get(nums[i]) <= k){
        //         return true;
        //     }
        //     map.put(nums[i],i);
        // }
        // return false;

        var map = new HashMap<Integer, Integer>();

        for(int i=0;i<nums.length;i++){
            Integer prev = map.put(nums[i], i);

            if(prev != null && (i - prev) <= k) return true;
        }
        return false;
    }
}
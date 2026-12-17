class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int tot = 0;
        for(int ele : nums){
            tot+=ele;
        }
        int curr1 = nums[0];
        int max = nums[0];
        int curr2 = nums[0];
        int min = nums[0];
        for(int i = 1; i<nums.length; i++){
            curr1 = Math.max(nums[i]+curr1,nums[i]);
            max = Math.max(curr1, max);
            curr2 = Math.min(nums[i]+curr2,nums[i]);
            min = Math.min(curr2,min);
        }
        if(max<0){
            return max;
        }
        return Math.max(tot-min,max);
    }
}
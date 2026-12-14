class Solution {
    public int maxSubArray(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }
        int sum=nums[0];
        int max_sum = nums[0];

        for(int i =1;i<nums.length;i++){
            sum = Math.max(nums[i],nums[i]+sum);
            max_sum = Math.max(max_sum,sum);
        }

        return max_sum;
    }
}
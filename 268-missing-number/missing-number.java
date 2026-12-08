class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length;

        int sum = 0;
        for(int i =0;i<=n;i++){
            sum+= i;
        }

        int givenSum=0;
        for(int m:nums){
            givenSum += m;
        }

        return sum - givenSum;
        
    }
}
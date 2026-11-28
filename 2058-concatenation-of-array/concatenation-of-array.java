class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[2*nums.length];

        int i=0;int j=0;
        while(j!= ans.length){
            if(i == nums.length){
                i=0;
            }
            ans[j] = nums[i];
            i++;
            j++;
        }

        return ans;
    }
}
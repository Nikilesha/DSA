class Solution {
    public int[] rearrangeArray(int[] nums) {

        /*
        --- my approach --- 
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        ArrayList<Integer> res = new ArrayList<>();
        
        for(int i = 0;i<nums.length;i++){
            if(nums[i] > 0){
                pos.add(nums[i]);
            }
            else{
                neg.add(nums[i]);
            }
        }

        for(int i =0;i<nums.length/2;i++){
            res.add(pos.get(i));
            res.add(neg.get(i));
        }
        int[] arr = new int[res.size()];

        for (int i = 0; i < res.size(); i++) {
            arr[i] = res.get(i);
        }   

        return arr;
        */

        int[] res = new int[nums.length];
        int posIndex = 0;
        int negIndex = 1;

        for(int i = 0;i<nums.length;i++){
            if(nums[i] > 0){
                res[posIndex] = nums[i];
                posIndex+=2;
            }
            else{
                res[negIndex] = nums[i];
                negIndex+= 2;
            }
        }
        return res;
    }

}
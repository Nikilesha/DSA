class Solution {
    public static int largest(int[] arr) {
        if(arr.length == 1){
            return arr[0];
        }
        int max_element = arr[0];
        for(int i =1;i<arr.length;i++){
            if(arr[i]>max_element && arr[i] != max_element){
                max_element = arr[i];
            }
        }
        
        return max_element;
        
    }
}

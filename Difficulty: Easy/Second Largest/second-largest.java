class Solution {
    public int getSecondLargest(int[] arr) {
        // code here
        if(arr.length == 1){
            return arr[0];
        }
        
        int largest = -1;
        int secondLargest = -1;
        
        for(int i =0;i<arr.length;i++){
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }
            
            if(arr[i] > secondLargest && arr[i] != largest){
                secondLargest = arr[i];
            }
        }
        
        return secondLargest;
    }
}
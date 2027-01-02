class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n];
        int k = 0;
        for(int i=0;i<n;i++){
            arr[i] = -1;
            int j;
            if(i==n-1){
                j=0;
            }
            else{
                j=i+1;
            }
            int count = 0;
            while(count<n-1){
                if(i!=j){
                    if(nums[j]>nums[i]){
                        arr[i] = nums[j];
                        break;
                    }
                    j++;
                    if(j==n){
                        j=0;
                    }
                }
                count++;
            }
           
        }
        return arr;
    }
}
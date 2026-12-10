class Solution {
    public int findPairs(int[] nums, int k) {
        int n = nums.length;
        if(k<0){
            return 0;
        }

        Arrays.sort(nums);
        
        int count = 0;
        for(int i=0;i<n;i++){
            if(i>0 && nums[i] == nums[i-1]){
                continue;
            }

            for(int j=i+1;j<n;j++){
                if(j>i+1 && nums[j] == nums[j-1]){
                    continue;
                }
                
                int val = Math.abs(nums[i] - nums[j]);
                if(val == k){
                    count++;
                    break;
                }
            }
        }
        return count;
    }
 }
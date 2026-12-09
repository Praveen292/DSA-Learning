class Solution {
    public int minPairSum(int[] nums) {
        int n = nums.length;

        int MaxSum = Integer.MIN_VALUE;

        Arrays.sort(nums);
        int l = 0;
        int r = n-1;

        int sum = 0;
        while(l < r){
            sum = nums[l] + nums[r];
            MaxSum = Math.max(sum,MaxSum);
            l++;
            r--;
        } 
        return MaxSum;          
    }
}
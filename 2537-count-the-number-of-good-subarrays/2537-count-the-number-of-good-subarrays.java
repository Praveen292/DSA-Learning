class Solution {
    public long countGood(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>(); 

        int l = 0;
        long p = 0;
        long c = 0;

        for(int r=0;r<n;r++){
            int freq = map.getOrDefault(nums[r],0);
            p = p + freq;
            map.put(nums[r],freq+1);

            while(p >= k){
                c = c + (n-r);
                int oldfreq = map.get(nums[l]);
                p = p - (oldfreq - 1);
                map.put(nums[l],oldfreq-1);
                l++;
            }
        }
        return c;
    }
}
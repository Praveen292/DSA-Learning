class Solution {
    public int[] nextGreaterElements(int[] nums) {
        Stack<Integer> st = new Stack<>();
        int n = nums.length;
        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = -1;
        }
        
        for(int i=0;i<2*n;i++){
            
            while(!st.isEmpty() &&  nums[st.peek()] < nums[i%n]){
                int index = st.pop();
                arr[index] = nums[i%n];
            }
            if(i < n){
                st.push(i);
            }
        }
        return arr;
    }
}
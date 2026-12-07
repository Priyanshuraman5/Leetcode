class Solution {
    public int longestOnes(int[] nums, int k) {
        int n = nums.length;
        int count = 0;
        int max = 0;
        int j =0;
        
        for(int i=0;i<n;i++){
            if(nums[i]==0) count++;
            while(count>k){
                if(nums[j]==0){
                    count--;
                }
                j++;
            }
           
            max = Math.max(max,i-j+1);
        }
        return max;
    }
}
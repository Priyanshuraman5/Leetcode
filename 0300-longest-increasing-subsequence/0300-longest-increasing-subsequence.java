class Solution {
    Integer[][] dp;
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        dp = new Integer[n][n];
        return func(nums,0,-1);

    }
    public int func(int[] nums, int idx, int prev){
        int n = nums.length;
        if(idx==n) return 0;
        if(dp[idx][prev+1]!=null) return dp[idx][prev+1];
        int pick = 0;
        if(prev==-1 || nums[idx]>nums[prev]){
            pick = 1 + func(nums,idx+1,idx);
        }
        
        int skip= func(nums,idx+1,prev);
        
        return dp[idx][prev+1] = Math.max(pick, skip);

    }
}
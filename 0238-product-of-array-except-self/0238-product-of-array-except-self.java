class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int prod = 1;
        int prod0 = 1;
        int count = 0;
        int idx = -1;
        for(int i=0;i<n;i++){
            if(nums[i]==0){
                count++;
            }
            if(count>1) return ans;
            if(nums[i]==0){
                idx = i;
                continue;
            }
            else{
                prod = prod * nums[i];
            }
            prod0 = prod0*nums[i];
        }
        if(count==1){
            ans[idx] = prod;
            return ans;
        }
        for(int i=0;i<n;i++){
            ans[i] = prod0/nums[i];
        }
        return ans;
    }
}
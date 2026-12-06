class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int mul = 1;
        int count0 = 0;
        int withoutmul = 1;
        for(int i=0;i<n;i++){
            mul = mul * nums[i];
            if(nums[i]==0) count0++;
            if(nums[i]!=0){
                withoutmul *= nums[i];
            }
        }
        if(count0>1) return ans;
        System.out.println(" hello ");
        for(int i=0;i<n;i++){
            if(nums[i]!=0 && mul!=0){
                System.out.println(" hello ");
                ans[i] = mul/nums[i];
            }
            else if( nums[i]!=0 && mul == 0){
                
                ans[i] = 0;
            }
            else if(nums[i]==0 && mul==0){
                ans[i] = withoutmul;
            }
        }

        return ans;
    }
}
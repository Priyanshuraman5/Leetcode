class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;
        for(int i=0;i<k;i++){
            sum += nums[i]; 
        }
        double ans = (double) sum/k;
        int j = 0;
        for(int i=k;i<n;i++){
            sum = sum + nums[i] - nums[j];
            double x = (double) sum/k;
            System.out.println(" ans "+x);
            ans = Math.max(ans,x);
            j++;
        }
        return ans;
    }
}
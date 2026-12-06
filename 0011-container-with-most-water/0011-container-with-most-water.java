class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int ans = 0;
        int start = 0;
        int end = height.length-1;
        while(start<end){
            int max = Math.min(height[start],height[end]);
            ans = Math.max((end-start)*max,ans);
            if(height[start]<height[end]){
                start++;
            }
            else{
                end--;
            }
        }
        return ans;
         
        
    }
}
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> ans = new ArrayList<>();
        int max = candies[0];
        int n = candies.length;
        for(int i=0;i<n;i++){
            max = Math.max(candies[i],max);
        }
        for(int i=0;i<n;i++){
            int x = candies[i]+extraCandies;
            if(x<max){
                ans.add(false);
            }
            else{
                ans.add(true);
            }
        }
        return ans;
    }
}
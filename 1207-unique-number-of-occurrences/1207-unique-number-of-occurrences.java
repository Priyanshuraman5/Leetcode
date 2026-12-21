class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        int n = arr.length;
        
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            int freq = map.getOrDefault(arr[i],0)+1;
            map.put(arr[i],freq);
        }
        boolean has = new HashSet<>(map.values()).size() < map.size();
        return !has;
    }
}
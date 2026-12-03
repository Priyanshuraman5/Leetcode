class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int end = arr.length-1;
        int start = 0;
        while(start<end){
            if(!vowel(arr[start])){
                start++;
            }
            else if(!vowel(arr[end])){
                end--;
            }
            else{
                char store = arr[start];
                arr[start] = arr[end];
                arr[end] = store;
                start++;
                end--;
            }
        }
        return String.valueOf(arr);
    }
    public boolean vowel(char ch){
        if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
            return true;
        }
        return false;
    }
}
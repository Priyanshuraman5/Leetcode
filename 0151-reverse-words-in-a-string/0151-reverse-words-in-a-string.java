class Solution {
    public String reverseWords(String s) {
        Stack<Character> st = new Stack();
        StringBuilder sb = new StringBuilder();
        int i = s.length()-1;
        while(i>=0 && s.charAt(i)==' '){
            i--;
            if(s.charAt(i)!=' '){
                break;
            }
        }
        int j = 0;
        while(j<s.length() && s.charAt(j)==' '){
            j++;
            if(s.charAt(j)!=' '){
                break;
            }
        }
        while(i>=j){
            if(s.charAt(i)!=' '){
                st.push(s.charAt(i));
            }
            else if(s.charAt(i)==' ' && !st.isEmpty()){
                while(!st.isEmpty()){
                    char ch = st.pop();
                    sb.append(ch);
                }
                if(i!=0) sb.append(' ');
            }
            i--;
        }
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        // int j = sb.length()-1;
        // while(j>=0 && sb.charAt(j)==' '){
        //     sb.remove(sb.charAt(j));
        //     if(sb.charAt(j)!=' ') break;
        // }
        return sb.toString();

    }
}
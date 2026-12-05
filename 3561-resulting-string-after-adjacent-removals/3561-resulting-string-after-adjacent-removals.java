class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        
        for(char i : s.toCharArray()){
            if(st.isEmpty()){
                st.push(i);
            }else if((i == 'z' && st.peek() == 'a') || (i == 'a' && st.peek() == 'z')){
                st.pop();
            }
            else if((i == (char)(st.peek() + 1)) || (i == (char)(st.peek() - 1))){
                st.pop();
            }else{
                st.push(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char i : st){
            sb.append(i);
        }
        return sb.toString();
    }
}
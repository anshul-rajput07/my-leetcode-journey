class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        
        for(char i : s.toCharArray()){
            if(st.isEmpty()){
                st.push(i);
            }
            else if(Math.abs(st.peek() - i) == 1 || Math.abs(st.peek() - i) == 25){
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
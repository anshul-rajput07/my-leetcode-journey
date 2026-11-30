class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        for(String i : tokens){
            if(i.equals("+")){
                int num1 = st.pop();
                int num2 = st.pop();
                int num3 = num1 + num2;
                st.push(num3);
            }else if(i.equals("*")){
                int num1 = st.pop();
                int num2 = st.pop();
                int num3 = num1 * num2;
                st.push(num3);
            }else if(i.equals("-")){
                int num1 = st.pop();
                int num2 = st.pop();
                int num3 = num2 - num1;
                st.push(num3);
            }else if(i.equals("/")){
                int num1 = st.pop();
                int num2 = st.pop();
                int num3 = num2 / num1;
                st.push(num3);
            }else{
                st.push(Integer.valueOf(i));
            }
        }
        return st.pop();
    }
}
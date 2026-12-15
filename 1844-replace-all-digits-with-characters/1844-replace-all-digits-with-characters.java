class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        for(char ch : s.toCharArray()){
            if(ch>='a' && ch <= 'z'){
                ans += ch;
            }else{
                ans += (char)(ans.charAt(ans.length() - 1) + (ch - '0'));
            }
        }
        return ans;
    }
}
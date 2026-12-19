class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder builder = new StringBuilder();
        for (String w : words) {
            builder.append(w);
            if (builder.length() > s.length()) return false;
            if (builder.length() == s.length()) return builder.toString().equals(s);
        }
        return false;
    }
}

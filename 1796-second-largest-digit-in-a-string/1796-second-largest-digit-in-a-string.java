class Solution {
    public int secondHighest(String s) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(char ch : s.toCharArray()){
            int num = ch - '0';
            if(num <= 9 && num >= 0){
                if(num > max1){
                    max2 = max1;
                    max1 = num;
                }else if(num > max2 && max1 != num){
                    max2 = num;
                }
            }
        }
        if(max2 != Integer.MIN_VALUE){
            return max2;
        }
        return -1;
    }
}
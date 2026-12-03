class Solution {
    public int pivotInteger(int n) {
        int sum1 = n * ( n + 1) / 2;
        int value = -1;
        int sum2 = 0;
        for(int i = n ; i > 0 ; i--){
            sum2 += i;
            if(sum1 == sum2){
                value = i;
                break;
            }
            sum1 -= i;
        }
        return value;
    }
}
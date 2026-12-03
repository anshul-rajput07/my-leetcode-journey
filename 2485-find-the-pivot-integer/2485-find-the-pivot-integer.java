class Solution {
    public int pivotInteger(int n) {
        int sum1 = n * ( n + 1) / 2;
        int x = (int)Math.sqrt(sum1);

        if(x * x == sum1){
            return x;
        }
        return -1;
    }
}
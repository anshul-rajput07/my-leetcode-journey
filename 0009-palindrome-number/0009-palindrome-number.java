class Solution {
    public boolean isPalindrome(int x) {
        int n=x;
        if (n < 0) {
            return false;
        }
        int rev=0;
        
        
        while(x!=0){
            int rem=x%10;
            rev=rev*10+rem;
            x=x/10;


        }
        
        return(rev==n);
        }
        
    }
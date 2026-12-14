class Solution {
    public boolean isPalindrome(int x) {
        if(x<0)
        return false;
        int y=x;
        int reverse=0;
        int remender;
        while(x!=0){
            remender=x%10;
            reverse=reverse*10+remender;
            x/=10;

        }
        if(reverse==y)
        return true;
        else
        return false;
    }
}
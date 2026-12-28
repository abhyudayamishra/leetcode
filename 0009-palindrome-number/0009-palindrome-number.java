class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int original = x;
        int reverse = 0;
        while(x>0){
            int num = x%10;
            reverse = reverse*10 + num;
            x = x/10;
        }
        if(reverse == original){
            return true;
        }else{
            return false;
        }
    }
}
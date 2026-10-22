class Solution {
public:
    bool isPalindrome(int x) {
        if(x<0 || (x%10 == 0 && x !=0)){
            return false;
        }
        int rH = 0;
        while(x>rH){
            int digit = x% 10;
            rH =  rH * 10 + digit;
            x/=10;
        }
        return x == rH || x == rH/10 ;
    }
};
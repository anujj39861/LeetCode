class Solution {
    public boolean isPowerOfThree(int n) {
        if(n<=0){
            return false;
        }
        long output = 1;
        while(output < n){
            output = output * 3;
        }
        if(output == n){
            return true;
        }
        else{
            return false;
        }
    }
}
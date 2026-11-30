class Solution {
    public boolean isPowerOfTwo(int n) {
        if (n <= 0) return false;
        long output = 1;
        while(output < n){
            output = output * 2;
        }
        if(output == n){
            return true;
        }else{
            return false;
        }
    }
}
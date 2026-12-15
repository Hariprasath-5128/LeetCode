class Solution {
    public boolean isPowerOfThree(int n) {
        /*
        if(n == 1)
            return true;

        if (n<=0 || n%3 != 0)
            return false;
        
        return isPowerOfThree(n/3);
        */

        return n > 0 && 1162261467 % n == 0; // that number is the largest number in the power of 3 (3^19)
    }
}
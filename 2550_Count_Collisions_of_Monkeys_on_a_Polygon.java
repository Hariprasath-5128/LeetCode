class Solution {
    public int monkeyMove(int n) {
        long mod = 1000000007;

        long total = power(2, n, mod);

        //Total - 2 (all moves in either clockwise or anticlockwise)
        return (int)((total - 2 + mod) % mod);
    }
    
    //Refer the modulus property before
    public long power(int x, int n, long mod){
        if( n == 0 )
            return 1;

        long half = power(x, n/2, mod);
        long ans = (half * half) % mod;

        if( n % 2 != 0 )
            return (x * ans) % mod;
        
        return ans % mod;
    }
}
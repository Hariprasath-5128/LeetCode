/*class Solution {
    static final long MOD = 1_000_000_007L;
    public int countGoodNumbers(long n) {
        long answer = 1;
        long result = count(n, answer);
        return (int) (result % MOD) ;
    }

    public long count(long n, long answer){
        if(n == 1)
            return 5; //5 ways (0, 2, 4, 6, 8) at 0th index

        if(n % 4 == 2) // In these case, we can see that 5 is replicated while splitted 
        //for ex: n = 6 ((5-4-5)--(5-4-5)) --> this is not correct
            return count((n - 1), answer) * 4 % MOD;

        answer = count(n/2, answer);

        if(n % 2 != 0){
            int factor = (n % 4 == 1) ? 5 : 4; //take n = 5 and 3 here for better understanding
            return (answer * factor * answer) % MOD;
        }
        else{
            return (answer * answer) % MOD;
        }
    }
}

*/


class Solution {
    static final long MOD = 1_000_000_007L;
    public int countGoodNumbers(long n) {
        //Actual answer :5^(n+1/2) * 4^(n/2)
        long odd = (n+1)/2;
        long even = n/2;
        long firstPart = count(5, odd);
        long secondPart = count(4, even);
        return (int) ((firstPart * secondPart) % MOD) ;
    }

    public long count(long base, long power){
        if(power == 0)
            return 1; 

        long half = count(base, power/2);
        long answer = (half * half) % MOD;

        if(power % 2 != 0){
            return (base * answer) % MOD;
        }
        else{
            return (answer) % MOD;
        }
    }
}
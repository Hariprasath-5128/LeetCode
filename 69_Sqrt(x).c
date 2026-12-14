class Solution {
    public int mySqrt(int x) {

        if(x < 0) return -1; 
        if(x == 0 || x == 1) return x;

        int low = 1;
        int high = (x/2) + 1;

        while(low < high){

            int i = low + (high - low)/2;

            if(i * i == x){
                return i;
            }

            if(i > x / i){   //     i > (x/i) because i*i causes the overflow
                high = i;
            }

            else {
                low = i + 1;
            }
        }

        return low - 1;
    }
}

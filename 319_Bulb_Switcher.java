class Solution {
    public int bulbSwitch(int n) {
        /*from upto the n- numbers if 
         BULB is ON: Odd no. of factors (no. that has perfect square)
         BULB is OFF: Even no. of factors (no. that does'nt have perfect square)
         
         So return with perfect square below the n
         */

        return (int) Math.sqrt(n);
    }
}
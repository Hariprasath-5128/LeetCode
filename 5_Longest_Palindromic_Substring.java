/*
 
Method: Expand around center O(n^2)

class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int maxLen = 0;
        int maxL = -1;
        int maxR = -1;
        String res = "";

        //Instead of making each and every possible substring; i'm going to select a particular character as center and expand around it
        for(int i = 0; i < n; i++){
            char center = s.charAt(i);

            //Odd Length (center exists)
            int l = i;
            int r = i;
            while((l >= 0 && r < n) && s.charAt(l) == s.charAt(r)){
                if(maxLen < (r - l + 1)){
                    maxLen = r - l + 1;
                    maxL = l;
                    maxR = r;
                }
                l--;
                r++;
            }

            //Even Length (center doesn't exists)
            l = i;
            r = i+1;
            while((l >= 0 && r < n) && s.charAt(l) == s.charAt(r)){
                if(maxLen < (r - l + 1)){
                    maxLen = r - l + 1;
                    maxL = l;
                    maxR = r;
                }
                l--;
                r++;
            }
        }

        for(int i = maxL; i <= maxR; i++)
            res += String.valueOf(s.charAt(i));

        return res;
    }
}
*/

//This is the standard Manaver Algo; TC: O(n)
//Overall Review: Same as above; but saving the previous computed result to use in future

class Solution {
    public String longestPalindrome(String s) {

        // Step 1: Transform the string [To make it odd length (centered palindrome) for the both odd and even lengthed string]
        StringBuilder sb = new StringBuilder("#");

        for (int i = 0; i < s.length(); i++) {
            sb.append(s.charAt(i));
            sb.append("#");
        }

        String t = sb.toString();
        int n = t.length();

        // Step 2: Initialize the radius array - Shows how much length of palindrome at index 'i'
        int[] P = new int[n];

        //center - Previous longest palindrome's center
        //right - right boundry of the center's palindrome (right variable is updated even for the smallest palindrome for the future [helps to update all the P[i]])
        int center = 0;
        int right = 0;
        int maxLen = 0;
        int maxCenter = 0;

        for(int i = 0; i < n; i++){

            int mirror = 2 * center - i;

            if(i < right)
                P[i] = Math.min(right - i, P[mirror]); //See example on both cases
            
            int l = i - P[i] - 1;
            int r = i + P[i] + 1;

            while((l >= 0 && r < n) && t.charAt(l) == t.charAt(r)){
                P[i]++;
                l--;
                r++;
            }

            if(i + P[i] > right){
                center = i;
                right = i + P[i];
            }
            /*
            
            Where?                    Meaning of P[i]
            Original string            Entire palindrome length
            Transformed string        Radius / extension distance from the centre

             */
            if(maxLen < P[i]){ //P[i] = (r - l + 1)/2
                maxLen = P[i];
                maxCenter = i;
            }
        }

        int start = (maxCenter - maxLen)/2;
        return s.substring(start, start + maxLen);
    }
}
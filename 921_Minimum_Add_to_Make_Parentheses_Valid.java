class Solution {
    public int minAddToMakeValid(String s) {
        int ans = 0;int close = 0;
        for(char c: s.toCharArray()){
            if(c == '('){
                ans++;
            }

            else if(c == ')'){

                if(ans > 0)
                    ans--;

                else
                    close++;

            }
        }

        return ans + close;
    }
}
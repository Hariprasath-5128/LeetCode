class Solution {
    public String countAndSay(int n) {
        int i = 0;
        String result = "1";

        while(i < n-1){

            int ptr = 0;
            StringBuilder sb = new StringBuilder();
            for(int j = 0; j < result.length(); j++){
                if(j != result.length()-1 && result.charAt(j) == result.charAt(j+1)){
                    continue;
                }

                int count = j - ptr + 1;
                char c = result.charAt(j);
                sb.append(count).append(c);

                ptr = j + 1;
            }
            
            result = sb.toString();
            i++;
        }

        return result;
    }
}
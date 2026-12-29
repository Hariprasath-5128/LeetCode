class Solution {
    public List<List<String>> partition(String s) {

        List<List<String>> op = new ArrayList<>();
        List<String> tl = new ArrayList<>();
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        for(int i = 0; i < n; i++){
            for(int j = i; j < n; j++){
                String t = s.substring(i, j + 1);
                String reversed = new StringBuilder(t).reverse().toString();

                dp[i][j] = t.equals(reversed);
            }
        }

        pp(op, tl, s, 0, dp);

        return op;
    }

    public void pp(List<List<String>> op, List<String> tl, String s, int index, boolean[][] dp){

        if(index == s.length()){
            op.add(new ArrayList<>(tl));
            return;
        }

        for(int i = index; i < s.length(); i++){

            String temp = s.substring(index, i + 1);

            if(dp[index][i]){
                tl.add(temp);
                pp(op, tl, s, i + 1, dp);
                tl.remove(tl.size() - 1);
            }
        }
    }
}
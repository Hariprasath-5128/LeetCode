class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> str = new ArrayList<>();
        int open = 0;
        int close = 0;
        generate("", open, close, n, str);

        return str;
    }

    public void generate(String s, int open, int close, int n, List<String> str){
        if (open == n && close == n) {
            str.add(s);
            return;
        }

        if(open < n)
            generate((s + "("), open + 1, close, n, str);

        if(open > close)
            generate((s + ")"), open, close + 1, n, str);
    }
}
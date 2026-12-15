class Solution {
    public List<String> letterCombinations(String digits) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(2, "abc");
        map.put(3, "def");
        map.put(4, "ghi");
        map.put(5, "jkl");
        map.put(6, "mno");
        map.put(7, "pqrs");
        map.put(8, "tuv");
        map.put(9, "wxyz");

        List<String> str = new ArrayList<>();
        generate(digits, 0, new StringBuilder(), str, map);
        return str;
    }

    public void generate(String digits, int currIndex, StringBuilder currStr, List<String> str, HashMap<Integer, String>map){
        if(currIndex == digits.length()){
            str.add(currStr.toString());
            return;
        }

        String letters = map.get(digits.charAt(currIndex) - '0');
        for(int i = 0; i < letters.length(); i++){

            //Add the character
            currStr.append(letters.charAt(i));

            generate(digits, currIndex + 1, currStr, str, map);

            //Delete the character
            currStr.deleteCharAt(currStr.length() - 1);
        }
    }
}
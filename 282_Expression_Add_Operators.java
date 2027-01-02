class Solution {
    List<String> result = new ArrayList<>();
    String num;
    int target;

    public List<String> addOperators(String num, int target) {
        this.num = num;
        this.target = target;

        helper(0, "", 0L, 0);

        return result;
    }

    public void helper(int index, String expression, long resSoFar, long prevNum){
        
        if(index == num.length()){
            if(resSoFar == target){
                result.add(expression);
                return;
            }
        }

        for(int j = index; j < num.length(); j++){
            if(j > index && num.charAt(index) == '0') // Skipping the leading zeroes expression
                break;

            long number = Long.parseLong(num.substring(index, j + 1));
            
            if(index == 0)
                helper(j + 1, expression + number, number, number); //First character should be number
            
            else{
                helper(j + 1, expression + '+' + number, resSoFar + number, number);
                helper(j + 1, expression + '-' + number, resSoFar - number, -number);
                helper(j + 1, expression + '*' + number, resSoFar - prevNum + prevNum * number, prevNum * number);
            }
        }
        
    }
}
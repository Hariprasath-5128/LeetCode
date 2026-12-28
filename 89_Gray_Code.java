class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> op = new ArrayList<>();
        op.add(0);

        for(int i = 1 ; i <= n; i++){
            List<Integer> temp = new ArrayList<>();

            // 0 + Same order
            for(int j = 0; j < op.size(); j++){
                temp.add(op.get(j));
            }

            // 1 + reverse Order (op)
            for(int j = op.size()-1; j >= 0; j--){
                temp.add(op.get(j) | (1 << (i-1)));
            }

            op = temp;
        }

        return op;
    }
}
class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> op = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        combo3(op, temp, 1, 0, n, k);
        return op;
    }

    public void combo3(List<List<Integer>> op, List<Integer> temp, int num, int sum, int target, int size){

        if(sum > target || temp.size() > size || num > 10) return; 

        if(temp.size() == size && sum == target){
            op.add(new ArrayList<>(temp));
            return;
        }

        sum += num;
        temp.add(num);
        combo3(op, temp, num + 1, sum, target, size);

        sum -= num;
        temp.remove(temp.size() - 1);
        combo3(op, temp, num + 1, sum, target, size);
    }
}
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> op = new ArrayList<>();
        List<Integer> tl = new ArrayList<>();
        combo(op, tl, 0, target, candidates, 0);

        return op;
    }

    public void combo(List<List<Integer>> op, List<Integer> tl, int index, int target, int[] candidates, int sum){

        if(sum > target || index >= candidates.length) return;

        if(target == sum){
            op.add(new ArrayList<>(tl));
            return;
        }

        sum += candidates[index];
        tl.add(candidates[index]);
        combo(op, tl, index, target, candidates, sum);

        sum -= candidates[index];
        tl.remove(tl.size() - 1);
        combo(op, tl, index + 1, target, candidates, sum);
    }
}
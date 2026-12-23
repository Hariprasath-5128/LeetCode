class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> op = new ArrayList<>();
        List<Integer> tl = new ArrayList<>();
        Arrays.sort(candidates);
        combo(op, tl, 0, target, candidates, 0);

        return op;
    }
    public void combo(List<List<Integer>> op, List<Integer> tl, int index, int target, int[] candidates, int sum){

        if(target == sum){
            op.add(new ArrayList<>(tl));
            return;
        }
        
        if(sum > target || index >= candidates.length) return;
        if(sum + candidates[index] > target) return;

        sum += candidates[index];
        tl.add(candidates[index]);
        combo(op, tl, index + 1, target, candidates, sum);

        sum -= candidates[index];
        tl.remove(tl.size() - 1);

        int next = index + 1;
        while(next < candidates.length && candidates[next] == candidates[index]){
            next++;
        }
        combo(op, tl, next, target, candidates, sum);
    }
}

/*

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> op = new ArrayList<>();
        List<Integer> tl = new ArrayList<>();

        Arrays.sort(candidates);

        combo(op, tl, 0, target, candidates);

        return op;
    }

    public void combo(List<List<Integer>> op, List<Integer> tl,
                      int index, int target, int[] candidates) {

        if (target == 0) {
            op.add(new ArrayList<>(tl));
            return;
        }

        for (int i = index; i < candidates.length; i++) {

            // Skip duplicates at the same recursion level
            if (i > index && candidates[i] == candidates[i - 1])
                continue;

            // Pruning
            if (candidates[i] > target)
                break;

            tl.add(candidates[i]);

            combo(op, tl, i + 1, target - candidates[i], candidates);

            // Backtrack
            tl.remove(tl.size() - 1);
        }
    }
}

*/
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> op = new ArrayList<>();
        List<Integer> tl = new ArrayList<>();
        int n = nums.length;
        permutation(op, tl, n, nums);

        return op;
    }

    public void permutation(List<List<Integer>> op, List<Integer> tl, int n, int[] nums){
        
        if(tl.size() == nums.length){
            op.add(new ArrayList<>(tl));
            return;
        }
        
        for(int i = 0; i < n; i++){
            if(!tl.contains(nums[i])){
                tl.add(nums[i]);
                permutation(op, tl, n, nums);
                tl.remove(tl.size()-1);
            }
        }
    }
}
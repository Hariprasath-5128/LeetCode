class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> op = new ArrayList<>();
        List<Integer> tl = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        Arrays.sort(nums);

        permutation2(nums, op, tl, 0, visited);

        return op;
    }

    public void
    permutation2(int[] nums, List<List<Integer>> op, List<Integer> tl, int index, boolean[] visited){
        if(index == nums.length){
            op.add(new ArrayList<>(tl));
            return;
        }

        for(int i = 0; i < nums.length; i++){
            if(!visited[i]){
                tl.add(nums[i]);
                visited[i] = true;

                permutation2(nums, op, tl, index + 1, visited);

                tl.remove(tl.size() - 1);
                visited[i] = false;
                
                int next = i;
                while(next < nums.length - 1 && nums[next] == nums[next + 1])
                    next++;

                i = next;
            }
        }
    }
}
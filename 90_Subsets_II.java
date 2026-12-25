import java.util.*;

class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> op = new ArrayList<>();
        List<Integer> tl = new ArrayList<>();
        Arrays.sort(nums);

        subset(op, tl, nums, 0);

        return op;
    }

    public void subset(List<List<Integer>> op, List<Integer> tl, int[] nums, int index){
        if(index == nums.length){
            op.add(new ArrayList<>(tl));
            return;
        }

        //Include i
        tl.add(nums[index]);
        subset(op, tl, nums, index + 1);

        //Exclude i
        tl.remove(tl.size() - 1);
        int next = index;
        while(next < nums.length && nums[index] == nums[next]){
            next++;
        }
        subset(op, tl, nums, next);
    }
}
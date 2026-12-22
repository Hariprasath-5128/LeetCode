class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> op = new ArrayList<>();
        List<Integer> tl = new ArrayList<>();
        combo(op, tl, 1, n, k);

        return op;
    }

    public void combo(List<List<Integer>> op, List<Integer> tl, int i, int n, int k){

        if(i > n + 1 || tl.size() > k) return;
        if (tl.size() + (n - i + 1) < k) return; //Pruning
        //tl.size() - already filled
        //(n - i + 1) - How many numbers can be filled
        //Above as sum - Number of possible output

        //k - Total number of combination with size-k

        if(tl.size() == k){
            op.add(new ArrayList<>(tl));
            return;
        }
        
        //Include i
        tl.add(i);
        combo(op, tl, i+1, n, k);

        //Backtrack and remove i
        tl.remove(tl.size()-1);
        combo(op, tl, i+1, n, k);
    }
}
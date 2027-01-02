class Solution {
    public List<String> generateBinaryStrings(int n) {
       List<String> l = new ArrayList<>();
       generate(l, n, "");
       return l;
    }

    public void generate(List<String> l, int n, String bin){
        if(n == bin.length()){
            l.add(bin);
            return;
        }

        generate(l, n, bin + "0");

        if(bin.isEmpty() || bin.charAt(bin.length()-1) != '1'){
            generate(l, n, bin + "1");
        }
    }
}
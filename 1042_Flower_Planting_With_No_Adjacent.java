class Solution {
    public int[] gardenNoAdj(int n, int[][] paths) {
        //Since each garden is connected to at most 3 gardens, there's always an available color for each garden. For example, if one garden is next to gardens with colors 1, 3, 4, then color #2 is available.

        //Always the m-Coloring is true here

        int len = paths.length;

        int[] vertColor = new int[n];
        Arrays.fill(vertColor, -1);

        //To place 4 types of flower (for all inputs)
        mColoring(paths, 4, n, vertColor, 0, 0);

        return vertColor;
    }

    public boolean canPlace(int[][] edges, int color, int[] vertColor, int currNode){
        int len = edges.length;

        for(int i = 0; i < len; i++){
            if(edges[i][0]-1 == currNode || edges[i][1]-1 == currNode){
                int other = (edges[i][0]-1 == currNode ? edges[i][1] : edges[i][0]) - 1;
                if(vertColor[other] == color)
                    return false;
                }
        }

        return true;
    }

    boolean mColoring(int[][] edges, int m, int n, int[] vertColor, int currNode, int prevColor){

        
        /*
        if(prevColor > m)
            return false;               -->this condition won't be needed as it is maintained by the return false after the for loop
        */

        if(currNode == n){
            return true;
        }

        for(int i = 1; i <= m; i++){
            if(canPlace(edges, i, vertColor, currNode)){

                vertColor[currNode] = i;

                if(mColoring(edges, m,n, vertColor, currNode + 1, i))
                    return true;

                vertColor[currNode] = -1;
            }
        }

        return false;
    }

}
class Solution {
    boolean graphColoring(int[][] edges, int m, int n) {
        int len = edges.length;

        int[][] adjMat = new int[n][n];

        for(int i = 0; i < len; i++){
            int from = edges[i][0];
            int to = edges[i][1];

            adjMat[from][to] = 1;
            adjMat[to][from] = 1;
        }

        int[] vertColor = new int[n];
        Arrays.fill(vertColor, -1);

        return mColoring(adjMat, m, n, vertColor, 0, 0);
    }

    boolean canPlace(int[][] adjMat, int color, int[] vertColor, int currNode){
        int len = adjMat.length;

        for(int i = 0; i < len; i++){
            if(adjMat[currNode][i] == 1 && vertColor[i] == color)
                return false;
        }

        return true;
    }

    boolean mColoring(int[][] adjMat, int m, int n, int[] vertColor, int currNode, int prevColor){

        
        /*
        if(prevColor > m)
            return false;               -->this condition won't be needed as it is maintained by the return false after the for loop
        */

        if(currNode == n){
            return true;
        }

        for(int i = 1; i <= m; i++){
            if(canPlace(adjMat, i, vertColor, currNode)){

                vertColor[currNode] = i;

                if(mColoring(adjMat, m,n, vertColor, currNode + 1, i))
                    return true;

                vertColor[currNode] = -1;
            }
        }

        return false;
    }

}
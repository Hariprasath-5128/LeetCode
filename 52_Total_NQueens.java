class Solution {
    public int totalNQueens(int n) {

        boolean[][] visited = new boolean[n][n];
        int ways = nQueens(visited, 0, n, 0);;
        return ways;
    }

    public boolean canPlace(boolean[][] visited, int row, int col){

        int n = visited.length;

        //Diagonally upwards left
        for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--){
            if(visited[i][j]) return false;
        }

        //Diagonally upwards right
        for(int i = row-1, j = col+1; i >= 0 && j < n; i--, j++){
            if(visited[i][j]) return false;
        }

        //Vertically Upwards
        for(int i = row-1; i >= 0; i--){
            if(visited[i][col]) return false;
        }

        return true;
    }

    public int nQueens(boolean[][] visited, int ways, int n, int row){
        if(row == n){
            ways++;
            return ways;
        }

        for(int idx = 0; idx < n; idx++){
            if(canPlace(visited, row, idx)){

                visited[row][idx] = true;

                ways = nQueens(visited, ways, n, row + 1);

                visited[row][idx] = false;
            }
        }

        return ways;
    }
}
class Solution {
    public List<List<String>> solveNQueens(int n) {

        boolean[][] visited = new boolean[n][n];
        List<List<String>> boards = new ArrayList<>();
        List<String> way = new ArrayList<>(Collections.nCopies(n, ".".repeat(n)));

        nQueens(visited, boards, way, n, 0);

        return boards;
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

    public void nQueens(boolean[][] visited, List<List<String>> boards, List<String> way, int n, int row){
        if(row == n){
            boards.add(new ArrayList<>(way));
            return;
        }

        for(int idx = 0; idx < n; idx++){
            if(canPlace(visited, row, idx)){
                StringBuilder sb1 = new StringBuilder(way.get(row));
                sb1.setCharAt(idx, 'Q');
                way.set(row, sb1.toString());
                visited[row][idx] = true;

                nQueens(visited, boards, way, n, row + 1);

                StringBuilder sb2 = new StringBuilder(way.get(row));
                sb2.setCharAt(idx, '.');
                way.set(row, sb2.toString());
                visited[row][idx] = false;
            }
        }
    }
}
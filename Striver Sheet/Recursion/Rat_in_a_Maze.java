class Solution {
    public List<String> findPath(int[][] grid) {
        List<String> result = new ArrayList<>();

        int n = grid.length;

        if(n == 0 || grid[0][0] == 0 || grid[n-1][n-1] == 0){
            return result;
        }

        boolean[][] visited = new boolean[n][n];
        
        pathWay(grid, result, 0, 0, "", visited);

        return result;
    }

    public void pathWay(int[][] grid, List<String> result, int row, int col, String way, boolean[][] visited){

        int n = grid.length;

        if(row < 0 || col < 0 || row >= n || col >= n || visited[row][col] || grid[row][col] == 0)
            return;

        if(row == n - 1 && col == n - 1){
            result.add(way);
            return;
        }

        visited[row][col] = true;

        pathWay(grid, result, row + 1, col, way + "D", visited);
        pathWay(grid, result, row, col - 1, way + "L", visited);
        pathWay(grid, result, row, col + 1, way + "R", visited);
        pathWay(grid, result, row - 1, col, way + "U", visited);
        
        visited[row][col] = false;
    }
}
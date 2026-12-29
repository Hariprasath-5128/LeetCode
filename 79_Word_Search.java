class Solution {
    public boolean exist(char[][] board, String word) {

        boolean answer = false;
        boolean[][] visited = new boolean[board.length][board[0].length];

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[0].length; j++){

                if(board[i][j] == word.charAt(0)){
                    answer |= wordSearch(board, word, 0, i, j, visited);
                }
            }
        }
        return answer;
    }

    public boolean wordSearch(char[][] board, String word, int index, int i, int j, boolean[][] visited){

        //Ordering of the base condition and the invalid if conditions are important
        if(index == word.length())
            return true;

        if(i < 0 || j >= board[0].length || j < 0 || i >= board.length)
            return false;

        if(visited[i][j])
            return false;

        if(word.charAt(index) == board[i][j]){
            visited[i][j] = true;
            if
            (   wordSearch(board, word, index + 1, i + 1, j, visited) ||
                wordSearch(board, word, index + 1, i, j + 1, visited) ||
                wordSearch(board, word, index + 1, i - 1, j, visited) ||
                wordSearch(board, word, index + 1, i, j - 1, visited)
            )
                return true;

            visited[i][j] = false;
        }

        return false;           
    }
}
class Solution {
    public void solveSudoku(char[][] board) {
        solver(board);
    }

    public boolean canPlace(char[][] board, int row, int col, char num){
        int n = board.length;

        //Column wise checking
        for(int i = 0; i < n; i++){
            if(num == board[i][col])
                return false;
        }

        //Row wise checking
        for(int i = 0; i < n; i++){
            if(num == board[row][i])
                return false;
        }

        //Box wise checking
        int boxRow = row / 3;
        int boxCol = col / 3;

        for(int i = boxRow*3; i < boxRow*3 + 3; i++){
            for(int j = boxCol*3; j < boxCol*3 + 3; j++){
                if(num == board[i][j])
                    return false;
            }
        }

        return true;
    }

    public boolean solver(char[][] board){

        int n = board.length;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                
                if(board[i][j] == '.'){
                    for(int k = 1; k <= 9; k++){

                        if(canPlace(board, i, j, (char)(48 + k))){
                            board[i][j] = (char) (48 + k);

                            if(solver(board))
                                return true;

                            board[i][j] = '.';
                        }
                    }

                    return false;
                }
            }
        }

        return true; //Confirms when all the slots are filled
    }
}
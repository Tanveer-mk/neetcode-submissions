class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i = 0; i<9; i++){
            HashSet<Character> check = new HashSet <>();
            for(int j = 0; j<9; j++){
                if(check.contains(board[i][j]) && board[i][j] != '.') return false;
                else check.add(board[i][j]);
            }
        }
        for(int i = 0; i<9; i++){
            HashSet<Character> check = new HashSet <>();
            for(int j = 0; j<9; j++){
                if(check.contains(board[j][i]) && board[j][i] != '.') return false;
                else check.add(board[j][i]);
            }
        }
        for(int i = 0; i<9; i++){
            HashSet<Character> check = new HashSet<>();
            for(int j = (i/3) * 3; j<((i/3)+1)*3; j++){
                for(int k = (i%3)*3; k<(((i%3)+1)*3);k++){
                    if(check.contains(board[j][k]) && board[j][k] != '.') return false;
                    else check.add(board[j][k]);
                }
            }
        }
        return true;
    }
}

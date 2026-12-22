class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap <Integer, HashSet<Character>> rows = new HashMap<>();
        HashMap <Integer, HashSet<Character>> cols = new HashMap<>();
        HashMap <String, HashSet<Character>> square = new HashMap<>();

        for(int r = 0; r<9; r++){
            rows.put(r, new HashSet<>()); 
            cols.put(r, new HashSet<>()); 
        }

        for(int r = 0; r<3; r++){
            for(int c = 0; c<3; c++){
                square.put(r+", "+c, new HashSet<>());
            }
        }


        for(int r = 0; r<9; r++){
            for(int c = 0; c<9; c++){
                if(board[r][c] == '.') continue;

                if(rows.get(r).contains(board[r][c]) || 
                cols.get(c).contains(board[r][c]) || 
                square.get(r/3+", "+c/3).contains(board[r][c])) return false;

                rows.get(r).add(board[r][c]);
                cols.get(c).add(board[r][c]);
                square.get(r/3+", "+c/3).add(board[r][c]);
            }
        }
        
        return true;
    }
}

class Solution {
    public boolean isValidSudoku(char[][] board) {
        ArrayList<HashSet<Character>> rowSet = new ArrayList<HashSet<Character>>();
        ArrayList<HashSet<Character>> colSet = new ArrayList<HashSet<Character>>();
        ArrayList<HashSet<Character>> boxSet = new ArrayList<HashSet<Character>>();
        //Initialize the hashsets in the the arraylists
        for (int i = 0; i < 9; i++) {
            rowSet.add(new HashSet<>());
            colSet.add(new HashSet<>());
            boxSet.add(new HashSet<>());
        }
        //Traversing through the sudoku
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                //If not empty
                if (board[i][j] != '.') {
                    int boxIndex = i/3 * 3 + j/3;
                    //If char is already present
                    if (rowSet.get(i).contains(board[i][j]) || colSet.get(j).contains(board[i][j])|| boxSet.get(boxIndex).contains(board[i][j])) {
                        return false;
                    }
                    //If not present
                    rowSet.get(i).add(board[i][j]);
                    colSet.get(j).add(board[i][j]);
                    boxSet.get(boxIndex).add(board[i][j]);
                }
            }
        }
        return true;
    }
}

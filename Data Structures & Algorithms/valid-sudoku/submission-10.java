class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer,Set<Character>> rows=new HashMap<>();
        Map<Integer,Set<Character>> cols=new HashMap<>();
        Map<String,Set<Character>> squares=new HashMap<>();
        for(int r=0;r<board.length;r++){
            for(int c=0;c<board[0].length;c++){
                if(board[r][c]=='.') continue;
                String keys=r/3+","+c/3;
                if(rows.computeIfAbsent(r,key->new HashSet<>()).contains(board[r][c])) return false;
                if(cols.computeIfAbsent(c,key->new HashSet<>()).contains(board[r][c])) return false;
                if(squares.computeIfAbsent(keys,key->new HashSet<>()).contains(board[r][c])) return false;
                rows.get(r).add(board[r][c]);
                cols.get(c).add(board[r][c]);
                squares.get(keys).add(board[r][c]);
            }
        }
        return true;
    }
}

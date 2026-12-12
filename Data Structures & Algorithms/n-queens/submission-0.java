class Solution {
    Set<Integer> colSet = new HashSet();
    Set<Integer> leftDiagSet = new HashSet();
    Set<Integer> rightDiagSet = new HashSet();
    List<List<String>> result = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        
        
        // if(n < 2) {
        //     return result;
        // } 

        char[][] board = new char[n][n];
        for (char[] row : board) {
            Arrays.fill(row, '.');
        }
        backtrack(0, board, n);
        return result;

    }

    void backtrack(int row, char[][] board, int n) {
        if(row == n) {
            List<String> currResult = new ArrayList();
            for(char[] r : board) {
                currResult.add(new String(r));
            }
            result.add(currResult);
            return;
        }

        for(int col = 0; col < n; col++) {
            if(colSet.contains(col) 
            || leftDiagSet.contains(col - row)
            || rightDiagSet.contains(col + row)) {
                continue;
            }
            
            colSet.add(col);
            leftDiagSet.add(col - row);
            rightDiagSet.add(col + row);
            board[row][col] = 'Q';

            backtrack(row + 1, board, n);

            
            colSet.remove(col);
            leftDiagSet.remove(col - row);
            rightDiagSet.remove(col + row);
            board[row][col] = '.';

        }
    }
}

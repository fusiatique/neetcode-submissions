class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, List<Integer>> m = new HashMap<>();
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row][col] == '.') continue;
                int num = board[row][col] - '0';
                m.computeIfAbsent(num, k -> new ArrayList<Integer>());
                m.get(num).add((row + 1) * 10 + col + 1);
            }
        }
        for (int i: m.keySet()) {
            List<Integer> positions = m.get(i);
            Set<Integer> rowTaken = new HashSet<>();
            Set<Integer> columnTaken = new HashSet<>();
            Set<Integer> squareTaken = new HashSet<>();
            for (int p: positions) {
                int row = p/10;
                int col = p%10;
                if (rowTaken.contains(row)) return false;
                rowTaken.add(row);
                if (columnTaken.contains(col)) return false;
                columnTaken.add(col);
                int square = ((row - 1) / 3) * 10 + (col - 1) / 3;
                if (squareTaken.contains(square)) return false;
                squareTaken.add(square);
            }
        }
        return true;
    }
}

class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, HashSet<Integer>> rows = new HashMap<>();
        Map<Integer, HashSet<Integer>> cols = new HashMap<>();
        Map<String, HashSet<Integer>> sq = new HashMap<>();

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') continue;
                int val = board[i][j] - '0';
                String sqK = i / 3 + "," + j / 3;

                if (rows.containsKey(i) && rows.get(i).contains(val)) return false;
                if (cols.containsKey(j) && cols.get(j).contains(val)) return false;
                if (sq.containsKey(sqK) && sq.get(sqK).contains(val)) return false;

                rows.computeIfAbsent(i, k -> new HashSet<>()).add(val);
                cols.computeIfAbsent(j, k -> new HashSet<>()).add(val);
                sq.computeIfAbsent(sqK, k -> new HashSet<>()).add(val);
            }
        }
        return true;
    }
}
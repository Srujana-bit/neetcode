
class Solution {
    public boolean isValidSudoku(char[][] board) {

        // Check rows
        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();

            for (int j = 0; j < 9; j++) {
                char num = board[i][j];

                if (num == '.') continue;

                if (set.contains(num)) return false;

                set.add(num);
            }
        }

        // Check columns
        for (int j = 0; j < 9; j++) {
            HashSet<Character> set = new HashSet<>();

            for (int i = 0; i < 9; i++) {
                char num = board[i][j];

                if (num == '.') continue;

                if (set.contains(num)) return false;

                set.add(num);
            }
        }

        // Check 3x3 boxes
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {

                HashSet<Character> set = new HashSet<>();

                int startRow = boxRow * 3;
                int startCol = boxCol * 3;

                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {

                        char num = board[startRow + i][startCol + j];

                        if (num == '.') continue;

                        if (set.contains(num)) return false;

                        set.add(num);
                    }
                }
            }
        }

        return true;
    }
}
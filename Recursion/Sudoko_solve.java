package dsa.recursion;

public class Sudoko_solve {
    public static void main(String[] args) {
        int[][] board = new int[][]{
                {3, 0, 6, 5, 0, 8, 4, 0, 0},
                {5, 2, 0, 0, 0, 0, 0, 0, 0},
                {0, 8, 7, 0, 0, 0, 0, 3, 1},
                {0, 0, 3, 0, 1, 0, 0, 8, 0},
                {9, 0, 0, 8, 6, 3, 0, 0, 5},
                {0, 5, 0, 0, 9, 0, 6, 0, 0},
                {1, 3, 0, 0, 0, 0, 2, 5, 0},
                {0, 0, 0, 0, 0, 0, 0, 7, 4},
                {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };
        if(sudoko(board,0,0))
            display(board);
        else
            System.out.println("no");
    }

    static boolean sudoko(int[][] b, int r, int c) {
        if (r == b.length) {
            return true;
        }
        if (c == b.length) {
            return sudoko(b, r + 1, 0);
        }
        if (b[r][c] != 0) {
            return sudoko(b, r, c + 1);
        }
        for (int i = 1; i <= 9; i++) {

            if (isSafe(b, r, c, i)) {
                b[r][c] = i;
                if(sudoko(b, r, c + 1))
                    return true;
                b[r][c] = 0;
            }
        }
        return false;
    }

    private static boolean isSafe(int[][] b, int r, int c, int n) {
        for (int i = 0; i < 9; i++) {
            if (b[r][i] == n)
                return false;
            if (b[i][c] == n)
                return false;
        }
        int sr = (r / 3) * 3;
        int sc = (c / 3) * 3;
        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++)
                if (b[i][j] == n)
                    return false;
        }
        return true;
    }
    static void display(int[][] maze){
        for(int [] row:maze){
            for(int e:row){
                System.out.print(e);
            }
            System.out.println();
        }
    }
}
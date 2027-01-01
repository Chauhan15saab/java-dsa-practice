package dsa.recursion;

public class LEET_Q51 {
    public static void main(String[] args){
    int n=4;
    boolean [][]b=new boolean[n][n];
        System.out.println(queens(b,0));
    }
    static int queens(boolean[][] board,int r){
        if(r== board.length){
            display(board);
            System.out.println();
            return 1;
        }
        int count=0;
        for(int c=0;c< board.length;c++){
            if(isSafe(board,r,c)){
                board[r][c]=true;
                count+=queens(board,r+1);
                board[r][c]=false;
            }
        }
        return count;
    }
    private static boolean isSafe(boolean[][] b,int r,int c){
        for(int i=0;i<r;i++){
            if(b[i][c])
                return false;
        }
        int maxleft=Math.min(r,c);
        for(int i=1;i<=maxleft;i++)
        {
            if(b[r-i][c-i])
                return false;
        }
        int maxright=Math.min(r,b.length-c-1);
        for(int i=1;i<=maxright;i++)
        {
            if(b[r-i][c+i])
                return false;
        }
        return true;
    }
    static void display(boolean[][] maze){
        for(boolean [] row:maze){
            for(boolean e:row){
                if(e==true)
                    System.out.print("Q");
                else
                    System.out.print("X");
            }
            System.out.println();
        }
    }
}

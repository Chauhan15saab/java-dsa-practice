package dsa.recursion;

public class Knight_Problem {
    public static void main(String[] args){
        int n=4;
        boolean [][] b=new boolean[n][n];
        System.out.println(knight(0,0,n,b));
    }
    static int knight(int r,int c,int n,boolean[][] b){
        if(n==0){
            display(b);
            System.out.println();
            return 1;
        }
        if(r==b.length)
            return 0;
        if(c==b.length)
            return knight(r+1,0,n,b);
        int count =0;
            if (isSafe(r,c,b)) {
                b[r][c]=true;
                count+=knight(r,c+1,n-1,b);
                b[r][c]=false;
            }
        count+=knight(r,c+1,n,b);
        return count;
    }
    private static boolean isSafe(int r,int c,boolean[][] b){
            if(r>=2&&c<b[0].length-1 && b[r-2][c+1])
                return false;
            if(r>=2&&c>=1&&b[r-2][c-1] )
                return false;
            if(r>=1&&c>=2&& b[r-1][c-2] )
                return false;
            if(r>=1&&c<b[0].length-2&&b[r-1][c+2] )
                return false;
            return true;
    }
    static void display(boolean[][] maze){
        for(boolean [] row:maze){
            for(boolean e:row){
                if(e)
                    System.out.print("K");
                else
                    System.out.print("X");
            }
            System.out.println();
        }
    }
}

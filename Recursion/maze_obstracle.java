package dsa.recursion;

public class maze_obstracle {
    public static void main(String[] args){
        boolean[][] maze={
                {true,true,true},
                {true,false,true},
                {true,true,true}};
        path("",maze,0,0);
    }
    static void path(String st,boolean [][] maze,int r,int c){
        if(r==maze.length-1&&c==maze[0].length-1)
        {
            System.out.println(st);
            return;
        }
        if(!maze[r][c])
            return;

        if(r<maze.length-1)
            path(st+"D",maze,r+1,c);
        if(c<maze[0].length-1)
            path(st+"R",maze,r,c+1);
        return;
    }}
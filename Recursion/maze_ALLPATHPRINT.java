package dsa.recursion;

import java.util.Arrays;

public class maze_ALLPATHPRINT {
    public static void main(String[] args){
        boolean[][] maze={
                {true,true,true},
                {true,true,true},
                {true,true,true}};
        int path[][]=new int [maze.length][maze.length];
        allpath("",maze,0,0,path,1);
    }
    static void allpath(String st,boolean[][] maze,int r,int c,int path[][],int step){
        if(r==maze.length-1 && c==maze[0].length-1){
            path[r][c]=step;
         for(int [] arr:path){
             System.out.println(Arrays.toString(arr));
         }
            System.out.println(st);
            System.out.println();
            return ;
        }
        if(!maze[r][c])
            return;
        maze[r][c]=false;
        path[r][c]=step;
        if(r<maze.length-1)
            allpath(st+"D",maze,r+1,c,path,step+1);
        if(c<maze[0].length-1)
            allpath(st+"R",maze,r,c+1,path,step+1);
        if(r>0)
            allpath(st+"U",maze,r-1,c,path,step+1);
        if(c>0)
            allpath(st+"L",maze,r,c-1,path,step+1);
        maze[r][c]=true;
        path[r][c]=0;
        return;
    }
}

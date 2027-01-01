package dsa.recursion;

import java.util.ArrayList;

public class maze {
    public static void main(String args[]){
        System.out.println(step_count(3,3));
        path("",3,3);
        System.out.println(pathlist("",3,3));
        pathdigonal("",3,3);
    }
    static int step_count(int r,int c){
        if(r==1||c==1)
            return 1;
        int l=step_count(r-1,c);
        int  r1=step_count(r,c-1);
        return l+r1;
    }
    static void path(String st,int r,int c){
        if(r==1&&c==1)
        {
            System.out.println(st);
            return;
        }
        if(r>1)
          path(st+"D",r-1,c);
        if(c>1)
            path(st+"R",r,c-1);
         return;
    }
    static ArrayList<String> pathlist(String st, int r, int c){
        if(r==1&&c==1)
        {
            ArrayList<String> l=new ArrayList<>();
            l.add(st);
            return l;
        }
        ArrayList<String> l1=new ArrayList<>();
        if(r>1) {
            l1.addAll(pathlist(st + "D", r - 1, c));

        }
        if(c>1)
            l1.addAll(pathlist(st+"R",r,c-1));
        return l1;
    }
    static void pathdigonal(String st,int r,int c){
        if(r==1&&c==1)
            System.out.println(st);
        if(c>1&&r>1)
            pathdigonal(st+"D",r-1,c-1);
        if(r>1)
            pathdigonal(st+"V",r-1,c);
        if(c>1)
            pathdigonal(st+"H",r,c-1);
    }
}

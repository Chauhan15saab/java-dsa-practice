package dsa.recursion;

import java.util.ArrayList;
import java.util.List;

public class permutation {
    public static void main(String[] args) {
        String st="abc";
        permutation("",st);
        System.out.println(permutationlist("",st));
        System.out.println(permutationcount("",st));
    }
    static void permutation(String p,String up){
        if(up.isEmpty())
        {
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        for(int i=0;i<=p.length();i++){
         String f= p.substring(0,i);
         String s=p.substring(i,p.length());
         permutation(f+ch+s,up.substring(1));
        }
    }
    static ArrayList<String> permutationlist(String p,String up) {

        if (up.isEmpty()){
            ArrayList<String> l1=new ArrayList<>();
            l1.add(p);
            return l1;
        }
        char ch=up.charAt(0);
        ArrayList<String> st = new ArrayList<>();
        for(int i=0;i<=p.length();i++){
            String a=p.substring(0,i);
            String b=p.substring(i,p.length());
            st.addAll(permutationlist(a+ch+b,up.substring(1)));
        }
return st;
    }
    static int permutationcount(String p,String up){
        if(up.isEmpty())
            return 1;
        int count =0;
        char ch=up.charAt(0);
        for(int i=0;i<p.length()+1;i++){
            String a=p.substring(0,i);
            String b=p.substring(i,p.length());
            count=count +permutationcount(a+ch+b,up.substring(1));
        }
        return count;
    }
}

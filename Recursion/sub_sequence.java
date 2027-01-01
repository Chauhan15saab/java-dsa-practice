package dsa.recursion;

import java.util.ArrayList;

public class sub_sequence {
    public static void main(String[] args) {
        String st = "abc";
        subset(st, "");
        System.out.println(subsetlist(st,""));
    }

    static void subset(String st, String st2) {
        if (st.isEmpty()) {
            System.out.println(st2);
            return;
        }
        char ch = st.charAt(0);
        subset(st.substring(1), st2 + ch);
        subset(st.substring(1), st2);
    }
    static ArrayList<String> subsetlist(String st,String st2){
        if(st.isEmpty()){
            ArrayList<String> l=new ArrayList<>();
            l.add(st2);
            return l;
        }
        char ch = st.charAt(0);
        ArrayList<String> left =subsetlist(st.substring(1), st2 + ch);
        ArrayList<String> right =subsetlist(st.substring(1), st2);
        left.addAll(right);
        return left;
    }

}

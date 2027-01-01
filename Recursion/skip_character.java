package dsa.recursion;

public class skip_character {
    public static void main(String[] args){
        String st="bscavccaalakan";
        String st2="";
        String st1="APPLEMANGOAPPLE";
        skip(st,st2);
        System.out.println(skip2(st));
        String s=skipString(st1);
        System.out.println(s);
    }
    static void skip(String st,String st2){
        if(st.isEmpty()) {
            System.out.println(st2);
            return;
        }
        char ch=st.charAt(0);
        if(ch=='a'){
            skip(st.substring(1),st2);
        }
        else{
            skip(st.substring(1),st2+ch);
        }
    }
    static String skip2(String st){
        if(st.isEmpty())
            return "";
        char ch=st.charAt(0);
        if(ch=='a')
            return skip2(st.substring(1));
        else
            return ch+skip2(st.substring(1));
    }
    static String skipString(String st1){
        if(st1.isEmpty())
            return "";
        if(st1.startsWith("APPLE"))
            return skipString(st1.substring(5));
        else
            return st1.charAt(0)+skipString(st1.substring(1));
    }
}

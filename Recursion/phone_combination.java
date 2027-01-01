package dsa.recursion;
import java.util.*;
public class phone_combination {
    public static void main(String[] args){
phone1("","29");
        System.out.println(phone("29",""));
    }
    static void phone1(String p,String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        int digit=up.charAt(0)-'0';
        for(int i=(digit-2)*3;i<3*(digit-1);i++){
            char ch = (char)('a' + i);
            phone1(p+ch,up.substring(1));
        }
    }
    static ArrayList<String> phone(String up,String p){
        if(up.isEmpty()){
            ArrayList<String> l=new ArrayList<>();
            l.add(p);
            return l;
        }
        ArrayList<String> l=new ArrayList<>();
        int d=up.charAt(0)-'0';
        if(d<7){
            for(int i=(d-2)*3;i<(d-1)*3;i++){
                char ch=(char)('a'+i);
                l.addAll(phone(up.substring(1),p+ch));
            }
        }
        else if(d==7)
        {
            for(int i=(d-2)*3;i<(d-1)*3+1;i++){
                char ch=(char)('a'+i);
                l.addAll(phone(up.substring(1),p+ch));
            }
        }
        else if(d==8){
            for(int i=(d-2)*3+1;i<(d-1)*3+1;i++){
                char ch=(char)('a'+i);
                l.addAll(phone(up.substring(1),p+ch));
            }
        }

        else{
            for(int i=(d-2)*3+1;i<(d-1)*3+2;i++){
                char ch=(char)('a'+i);
                l.addAll(phone(up.substring(1),p+ch));
            }
        }
        return l;
    }
}


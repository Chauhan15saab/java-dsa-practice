package dsa;
import java.util.*;
public class linear_string {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        String nam = sc.next();
        char ch = sc.next().charAt(0);
        System.out.println(linear(nam, ch));
    }
        static boolean linear(String str,char c){
            if(str.length()==0)
                return false;
            for(int i=0;i<str.length();i++){
            if(c==str.charAt(i))
                return true;
            }
            return false;
        }
    }


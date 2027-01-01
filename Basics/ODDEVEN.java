package dsa;
import java.util.Scanner;
public class ODDEVEN{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=67;
        System.out.println(isOdd(n));
    }
    static boolean isOdd(int n){

        return (n&1)==1;
    }
}

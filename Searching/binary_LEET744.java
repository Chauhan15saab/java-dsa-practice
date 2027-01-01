package dsa;

import java.util.Scanner;

public class binary_LEET744 {
        public static void main(String args[]){
            Scanner sc=new Scanner(System.in);
            char arr[]={'c','f','j'};
            System.out.println(ceil(arr,'a'));
        }
        static char ceil(char chr[],char tar){
            int lb=0,ub=chr.length-1,mid=0;
            while(lb<=ub){
                mid=lb+(ub-lb)/2;
                if((int)(tar)<(int)(chr[mid]))
                    ub=mid-1;
                else if((int)(tar)>(int)(chr[mid]))
                    lb=mid+1;
            }
            return chr[lb%ub];
        }
    }


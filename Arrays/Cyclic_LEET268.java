package dsa;


import java.util.Arrays;

public class Cyclic_LEET268 {
        public static void main(String args[]){
            int []arr={4,0,1,2};
            cyclic(arr);
        }
        static void cyclic(int ar[]){
            int i=0;
            while(i<ar.length){
                int c=ar[i];
                if(c==ar.length) {
                    i++;
                    continue;
                }
                if(ar[i]!=ar[c]){
                    int t=ar[i];
                    ar[i]=ar[c];
                    ar[c]=t;
                }
                else{
                    i++;
                }
            }
            for(i=0;i<ar.length;i++){
                if(ar[i]==i)
                    continue;
                else
                   break;
            }
            System.out.println(i);
        }
    }

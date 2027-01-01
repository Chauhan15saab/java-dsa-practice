package dsa;

public class Squareroot_binarys {
    public static void main(String []args){
        int n=40;
        int presion=3;
        System.out.println(binary(n,presion));

    }
    static double binary(int a,int p){
        int lb=0;
        int ub=a;
        int l=0;
        double root=0.0;
        while (lb <= ub) {
            l=lb+(ub-lb)/2;
        if(l*l<a)
            lb=l+1;
        else if(l*l>a)
            ub=l-1;
        else
            return l;
        }
        root=ub;
        double inc= 0.1;
        for(int i=0;i<p;i++){
            while(root*root<a)
                root+=inc;
            root-=inc;
            inc/=10;
        }
        return root;

    }
}

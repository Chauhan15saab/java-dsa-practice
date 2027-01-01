package dsa.Tree;
import java.util.*;
public class Main {
    public static void main(String[] args){
//        Scanner sc=new Scanner(System.in);
//        BST tree =new BST();
//        int [] arr={5,2,7,1,4,6,9,8,3,10};
//      //  int []arr={1,2,3,4,5,6,7,8,9}; CHANGE IN POPULATE ADD MID AND CALL LEFT AND RIGHT
//        tree.populate(arr);
//        tree.display();
        AVL tree =new AVL();
        for(int i=0;i<1000; i++){
            tree.insert(i);
        }
        System.out.println(tree.height());
    }
}

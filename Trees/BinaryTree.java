package dsa.Tree;
import java.sql.SQLOutput;
import java.util.*;
public class BinaryTree {

    private static class Node{
        int value;
        Node left;
        Node right;
        public Node(int value){
            this.value=value;
        }
    }
    private Node root;
    public void insert(Scanner sc){
        System.out.println("Enter the root Node: ");
        int value=sc.nextInt();
        root=new Node(value);
        insert(sc,root);
    }
    private void insert(Scanner sc,Node node){
        System.out.println("Do you want to enter left of "+node.value);
        boolean left=sc.nextBoolean();
        if(left){
            System.out.println("Enter the value of the left of "+node.value);
            int value =sc.nextInt();
            node.left=new Node(value);
            insert(sc,node.left);
        }
        System.out.println("Do you want to enter right of "+node.value);
        boolean right=sc.nextBoolean();
        if(right){
            System.out.println("Enter the value of the right of "+node.value);
            int value =sc.nextInt();
            node.right=new Node(value);
            insert(sc,node.right);
        }
    }
    public void display(){
        display(root,"");
    }
    private void display(Node node,String indent){
        if(node==null){
            return;
        }
        System.out.println(indent+node.value);
        display(node.left,indent+"\t");
        display(node.right,indent+"\t");
    }
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        BinaryTree tree=new BinaryTree();
        tree.insert(sc);
        tree.display();
    }
}

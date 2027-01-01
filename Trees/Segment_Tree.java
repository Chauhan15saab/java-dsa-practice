package dsa.Tree;

public class Segment_Tree {
    public static void main(String[] args){
        int[] arr={3,8,6,7,-2,-8,4,9};
        Segment_Tree tree=new Segment_Tree(arr);
        tree.display();
        System.out.println(tree.query(1,6));
        tree.update(0,4);
        tree.display();
    }
    public class Node{
        int data;
        int startinterval;
        int endInterval;
        Node left;
        Node right;
        public Node (int startinterval,int endInterval){
            this.startinterval=startinterval;
            this.endInterval=endInterval;
        }
    }
    Node root;
public Segment_Tree(int [] arr){
    this.root=constructTree(arr,0,arr.length-1);
}
public Node constructTree(int[] arr,int s,int e){
    if(s==e){
        Node leaf=new Node(s,e);
        leaf.data=arr[s];
        return leaf;
    }
    Node node =new Node(s,e);
    int mid=(s+e)/2;
    node.left=constructTree(arr,s,mid);
    node.right=constructTree(arr,mid+1,e);
    node.data=node.left.data+node.right.data;
    return node;
}
    public void display() {
        display(this.root);
    }

    private void display(Node node) {
        if (node == null) {
            return;
        }

        String str = "";

        // Left child
        if (node.left != null) {
            str += "[" + node.left.startinterval + "-" + node.left.endInterval + "]="
                    + node.left.data;
        } else {
            str += "No Left";
        }

        // Current node
        str += " => [" + node.startinterval + "-" + node.endInterval + "]="
                + node.data + " <= ";

        // Right child
        if (node.right != null) {
            str += "[" + node.right.startinterval + "-" + node.right.endInterval + "]="
                    + node.right.data;
        } else {
            str += "No Right";
        }

        System.out.println(str);

        display(node.left);
        display(node.right);
    }
public int query(int qs,int qe){
    return this.query(this.root,qs,qe);
}
private int query(Node node,int qs,int qe){
    if(node.startinterval>=qs&&node.endInterval<=qe){
        return node.data;
    }
    else if(node.endInterval<qs || node.startinterval>qe)
        return 0;
    else
        return this.query(node.left,qs,qe)+this.query(node.right,qs,qe);
}
public void update(int index,int value){
    this.root.data=update(this.root,index,value);
}
private int update(Node node,int index,int value){
    if(index>=node.startinterval&&index<= node.endInterval){
        if(index==node.startinterval && index==node.endInterval){
            node.data=value;
            return node.data;
        }else{
            int leftAns=update(node.left,index,value);
            int rightAns=update(node.right,index,value);
            node.data=leftAns+rightAns;
            return node.data;
        }
    }
    return node.data;
}
}

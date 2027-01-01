package dsa.LinkedLIST;

public class LL {
    Node head;
    Node tail;
    int size;
    public LL(){
        this.size=0;
    }
    void insertFirst(int val){
        Node node=new Node(val);
        node.next=head;
        head=node;
        if(tail==null){
            tail=head;
        }
        size=size+1;
    }
    void insertLast(int val){
        if(tail==null){
            insertFirst(val);
            return;
        }
        Node node=new Node(val);
        tail.next=node;
        tail=node;
        size++;
    }
    void insertAtIndex(int val,int ind){
        if(ind==0) {
            insertFirst(val);
            return ;
        }
        if(ind==size) {
            insertLast(val);
            return;
        }
        Node temp=head;
        for(int i=1;i<ind;i++){
            temp=temp.next;
        }
        Node node =new Node(val,temp.next);
        temp.next=node;
        size++;
    }
    void insertRec(int val,int index){
        head=insertRec(val,index,head);
    }
    private Node insertRec(int val,int index,Node node){
        if(index==0){
            Node temp=new Node(val,node);
            size++;
            return temp;
        }
        node.next=insertRec(val,index-1,node.next);
        return node;
    }
    void display(){
        Node temp=head;
        while(temp!=null) {
            System.out.print(temp.val + "->");
            temp = temp.next;
        }
            System.out.println("END");
    }
    int  deleteFirst(){
        int value=head.val;
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return value;
    }
    int deleteLast(){
        if(size <=1){
            return deleteFirst();
        }
        Node secondLast=get(size-2);
        int value=tail.val;
        tail=secondLast;
        tail.next=null;
        return value;
    }
    int deleteIndex(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1)
            return deleteLast();
        Node pre=get(index-1);
        int val= pre.next.val;
        pre.next=pre.next.next;
        return val;
    }
    Node find(int value){
        Node node=head;
        while(node!=null){
            if(node.val == value){
                return node;
            }
            node=node.next;
        }
        return null;
    }
    public void list1(){
        reverse(head);
    }
    private void reverse(Node node){
        if(node==tail){
            head=tail;
            return;
        }
        reverse(node.next);
        tail.next=node;
        tail=node;
        tail.next=null;
    }
    Node get(int index){
        Node node=head;
        for(int i=0;i<index;i++){
            node=node.next;
        }
        return node;
    }
    private class Node{
        int val;
        Node next;
        public Node(int val){
            this.val=val;
        }
        public Node(int val,Node next){
            this.val=val;
            this.next=next;
        }
    }
}

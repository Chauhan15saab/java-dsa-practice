package dsa.LinkedLIST;

public class DLL {

    Node head;
    public void insertFirst(int val){
        Node node=new Node(val);
        node.next=head ;
        node.prev=null;
        if(head!=null){
            head.prev=node;
        }
        head=node;

    }
    public void insertAtLast(int val){
        Node node=new Node(val);
        node.next=null;
        if(head==null){
            node.prev=null;
            head=node;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=node;
        node.prev=temp;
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
    public void insertAfterNode(int val,int after){
        Node p=find(after);
        if(p==null){
            System.out.println("does not exist");
            return;
        }
        Node node=new Node(val);
        node.next=p.next;
        node.prev=p;
        p.next=node;
        if(node.next!=null) {
            node.next.prev = node;
        }
    }
    public void display(){
        Node node=head;
        Node last=null;
        while(node!=null){
            System.out.print(node.val+"->");
            last=node;
            node=node.next;
        }
        System.out.print("END");
        System.out.println();
        while(last!=null){
            System.out.print(last.val+"->");
            last=last.prev;
        }
        System.out.print("START");
        System.out.println();
    }
    private class Node{
        int val;
        Node next;
        Node prev;
        public Node(int val){
            this.val=val;
        }
        public Node (int val,Node next,Node prev){
            this.val=val;
            this.next=next;
            this.prev=prev;
        }
    }
}

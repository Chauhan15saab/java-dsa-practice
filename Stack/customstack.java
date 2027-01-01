package dsa.stack_queue;

public class customstack {
    protected int [] data;
    private static final int DefaultSize =10;
    int ptr=-1;
    public customstack(){
        this(DefaultSize);
    }
    public customstack(int size){
        this.data=new int[size];
    }
    public boolean push(int item){
        if(isFull()){
            System.out.println("STACK IS FULL");
            return false;
        }
        ptr++;
        data[ptr]=item;
        return true;
    }
    public int pop() throws Exception{
        if(isEmpty()){
            throw new Exception("Cannot pop from empty stack");
        }
        int removed=data[ptr];
        ptr--;
        return removed;
    }
    public int peek() throws Exception{
        if(isEmpty()){
            throw new Exception("Cannot peek from empty stack");
        }
        return data[ptr];
    }
    public boolean isFull(){
        if(ptr==data.length-1)
            return true;
        else
            return false;
    }
    private boolean isEmpty(){
        if(ptr==-1)
            return true;
        else
            return false;
    }
    public static void main(String[] args) throws Exception{
        customstack ob=new customstack(5);
        ob.push(10);
        ob.push(9);
        ob.push(8);
        ob.push(7);
        ob.push(6);
        ob.push(5);
        System.out.println(ob.pop());
        System.out.println(ob.pop());
        System.out.println(ob.pop());
        System.out.println(ob.pop());
        System.out.println(ob.pop());
        System.out.println(ob.pop());

    }
}

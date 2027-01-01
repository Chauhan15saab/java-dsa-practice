package dsa.stack_queue;

public class customQueue {
    private int [] data;
    public static final int default_size=10;
    int end=0;
    public customQueue(){
        this(default_size);
    }
    public customQueue(int size){
        this.data=new int[size];
    }
    public boolean isFull(){
        return end== data.length;
    }
    public boolean isEmpty(){
        return end==0;
    }
    public boolean insert(int item){
        if(isFull())
            return false;
        data[end++]=item;
        return true;
    }
    public int remove() throws Exception{
        if(isEmpty()){
            throw new Exception("Queue is Empty");
        }
        int removed=data[0];
        for(int i=1;i<end ;i++){
            data[i-1]=data[i];
        }
        end--;
        return removed;
    }
    public int front()throws Exception{
        if(isEmpty()){
            throw new Exception("Queue is empty");

        }
        return data[0];
    }
    public void display(){
        for(int i=0;i<end;i++){
            System.out.print(data[i]+" ");
        }
        System.out.println("end");
    }
    public static void main(String[] args) throws Exception{
        customQueue queue=new customQueue(5);
        queue.insert(5);
        queue.insert(10);
        queue.display();
        System.out.println(queue.remove());
        queue.display();
    }
}

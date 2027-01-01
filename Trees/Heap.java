package dsa.Tree;
import java.util.*;
public class Heap<T extends Comparable<T>> {

    private ArrayList<T> list;
    public Heap(){
        list=new ArrayList<>();
    }
    public int size() {
        return list.size();
    }
    private void swap(int f,int s){
        T temp=list.get(f);
        list.set(f, list.get(s));
        list.set(s,temp);
    }
    private int parent(int index){
        return (index-1)/2;
    }
    private int left(int index){
        return index*2+1;
    }
    private int right(int index){
        return index*2+2;
    }
    public void insert(T value){
        list.add(value);
        upheap(list.size()-1);
    }
    private void upheap(int index){
        if(index==0)
            return;
        int p=parent(index);
        if(list.get(index).compareTo(list.get(p))<0){
            swap(index,p);
            upheap(p);
        }
    }
    public T remove() throws Exception{
        if(list.isEmpty()){
            throw new Exception("List is Empty");
        }
        T temp=list.get(0);
        T last=list.remove(list.size()-1);
        if(!list.isEmpty()){
            list.set(0,last);
            downheap(0);
        }
        return temp;
    }
    private void downheap(int index){
        int min=index;
        int left=left(index);
        int right=right(index);
        if(left<list.size() &&list.get(min).compareTo(list.get(left))>0){
            min=left;
        }
        if(right<list.size()&&list.get(min).compareTo(list.get(right))>0){
            min=right;
        }
        if(min!=index){
            swap(min,index);
            downheap(min);
        }
    }
    public ArrayList<T> heapSort() throws Exception{
        ArrayList<T> data=new ArrayList<>();
        while(!list.isEmpty()){
            data.add(this.remove());
        }
        return data;
    }
    public static void main(String[] args) throws Exception{
    Heap<Integer> heap=new Heap<>();
    heap.insert(34);
    heap.insert(36);
    heap.insert(3);
    heap.insert(39);
    System.out.println(heap.remove());
    ArrayList arr=heap.heapSort();
        System.out.println(arr);
    }
}

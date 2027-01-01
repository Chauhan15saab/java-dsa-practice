package dsa.LinkedLIST;

public class main {
    public static void main(String[] args) {
        LL ob = new LL();
        ob.insertFirst(56);
        ob.insertFirst(57);
        ob.insertFirst(58);
        ob.insertFirst(59);
        ob.insertFirst(60);
        ob.insertAtIndex(69,5);
        ob.insertLast(99);
        ob.display();
//        ob.insertAtIndex(67,3);
        ob.insertRec(33,4);
//        System.out.println(ob.deleteFirst());
//        System.out.println(ob.deleteLast());
//        System.out.println(ob.deleteIndex(5));
//        System.out.println(ob.find(59));
        ob.display();
        ob.list1();
        ob.display();
//        DLL obj=new DLL();
//        obj.insertFirst(55);
//        obj.insertFirst(56);
//        obj.insertAtLast(57);
//        obj.insertAfterNode(95,56);
//        obj.display();
//        CLL object=new CLL();
//        object.insert(15);
//        object.insert(18);
//        object.deletion(15);
//        object.display();
    }
}

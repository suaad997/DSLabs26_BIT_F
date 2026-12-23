package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
        clist.addFirst(10);
        clist.addFirst(20);
        clist.addFirst(40);
        clist.addLast(30);
        clist.addLast(50);         ///        40 20 10 30 50
        System.out.println(clist.getFirst());//40
        System.out.println(clist.getLast());//50
        clist.removeFirst();
        clist.removeLast();
        clist.display();  // 20--> 10--> 30--> go first 20
        clist.rotate();
        clist.display(); // 10 -->30 -->20 -->  go first 10
//"ldf"


    }
}

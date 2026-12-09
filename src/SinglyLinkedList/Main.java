package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        //SinglyLinkedList<Integer> slist2=new SinglyLinkedList<Integer>();
        slist.addFirst("Arwa");
        slist.addFirst("Alanood");
        slist.addFirst("Safa");
        slist.addFirst("Batool");
        slist.addLast("Shahad");
        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
        slist.removeFirst();
        slist.display();









    }


}

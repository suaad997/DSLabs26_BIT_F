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
        slist.addLast("Aisha");
//  safa alanood arwa shahd
        System.out.println(slist.getFirst());//batool
        System.out.println(slist.getLast());//aisha
        slist.removeFirst();
        slist.removeLast();
        slist.display();









    }


}

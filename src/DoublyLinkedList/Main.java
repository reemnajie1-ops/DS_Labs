package DoublyLinkedList;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(1);
        dlist.addFirst(5);
        dlist.addLast(6);
        dlist.addLast(2);
        dlist.addLast(7);
        System.out.println(dlist.getFirst());
        System.out.println(dlist.getLast());


    }

}

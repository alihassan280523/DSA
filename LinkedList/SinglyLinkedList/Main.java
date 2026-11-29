import Packages.*;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList list=new SinglyLinkedList();

        list.insertAtEnd(1);
        list.insertAtStart(0);

        
        list.insertAtEnd(2);
        list.insertAtEnd(3);
        list.insertAtEnd(4);
        list.insertAtEnd(5);

        list.insertAt(2, 10);
        list.print();

        // System.out.println(list.contains(2));

        list.removeAtStart();
        list.print();

        list.removeAtEnd();
        list.print();

        list.removeAt(3);
        list.print();

        SinglyLinkedList list2=new SinglyLinkedList();

        list2.insertAtEnd(5);
        list2.insertAtEnd(2);
        list2.insertAtEnd(4);
        list2.insertAtEnd(3);
        list2.insertAtEnd(1);

        list2.print();
        list2.sortLinkedList();
        list2.print();

        list.sortLinkedList();
        list.print();

        list2.reverseList();
        list2.print();

        list.reverseList();
        list.print();
    }
}

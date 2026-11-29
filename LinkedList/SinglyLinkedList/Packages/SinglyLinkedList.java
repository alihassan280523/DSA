package Packages;

public class SinglyLinkedList {
    private Node head;
    private Node tail;
    private int size;

    public SinglyLinkedList(){
        head=tail=null;
        size=0;
    }

    public void insertAtEnd(Object value){
        if(head==null){
            head=tail=new Node(value);
            return;
        }

        Node newNode=new Node(value);

        if(head.next==null){
            head.next=newNode;
            tail=newNode;
        }
        else{
            tail.next=newNode;
            tail=newNode;
        }

        size++;
    }

    public void insertAtStart(Object value){
        if(head==null){
            head=tail=new Node(value);
            return;
        }

        Node newNode=new Node(value);
        newNode.next=head;
        head=newNode;
        size++;
    }

    public int size(){
        return size;
    }

    public void insertAt(int index,Object value){
        if(index<0||index>size){
            System.out.println("\ninvalid index, make sure to enter a value between 0 and "+(size-1)+"\n");
            return;
        }

        if(head==null){
            System.out.println("\nList is empty\n");
            return;
        }

        Node temp=head;

        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }

        Node newNode=new Node(value);
        newNode.next=temp.next;
        temp.next=newNode;
        size++;
        
    }

    public int contains(Object key){
        if(head==null){
            System.out.println("\nList is empty\n");
            return -1;
        }

        Node temp=head;
        int index=0;

        while(temp!=null){
            if(temp.value==key){
                return index;
            }

            temp=temp.next;
            index++;
        }

        return -1;
    }

    public void removeAtStart(){
        if(head==null){
            System.out.println("\nList is empty\n");
            return;
        }

        if(head.next==null){
            head=tail=null;
        }
        else{
            head=head.next;
        }

        size--;
    }

    public void removeAtEnd(){
        if(head==null){
            System.out.println("\nList is empty\n");
            return;
        }

        if(head.next==null){
            head=tail=null;
        }
        else{
            Node temp=head;
            while(temp.next!=tail){
                temp=temp.next;
            }

            tail=temp;
            tail.next=null;
        }

        size--;
        
    }

    public void removeAt(int index){
        if(index<0||index>size-1){
            System.out.println("\ninvalid index, make sure to enter a value between 0 and "+(size-1)+"\n");
            return;
        }
        
        if(head==null){
            System.out.println("\nList is empty\n");
            return;
        }

        Node temp=head;
        for(int i=0;i<index-1;i++){
            temp=temp.next;
        }

        temp.next=temp.next.next;
        size--;
    }

    public void print(){
        if(head==null){
            System.out.println("\nList is empty\n");
            return;
        }

        Node temp=head;

        while(temp!=null){
            System.out.print(temp.value+" ");
            temp=temp.next;
        }
        System.out.println("\n");
    }

    public void sortLinkedList(){
        Node current=head;
        Node itr=null;
        Object temp;

        while(current.next!=null){
            itr=current.next;

            while(itr!=null){
                if(((int)current.value>(int)itr.value)){
                    temp=itr.value;
                    itr.value=current.value;
                    current.value=temp;
                }
                
                itr=itr.next;
            }

            current=current.next;

        }
    }

    public void reverseList(){
        Node start=head;
        Node end=tail;
        Node t;
        Object temp;

        while(start!=end&&end.next!=start){
            t=start;
            while(t.next!=end){
                t=t.next;
            }

            temp=start.value;
            start.value=end.value;
            end.value=temp;

            end=t;
            start=start.next;
        }
    }
}

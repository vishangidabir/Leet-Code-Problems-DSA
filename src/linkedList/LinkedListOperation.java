package linkedList;

public class LinkedListOperation {
    Node head;
    private int size;

    public LinkedListOperation() {
        this.size = 0   ;
    }

    class Node{
        String data;
        Node next;

        Node(String data){
            this.data = data;
            this.next = null;
            size++;
        }
    }

    //add - first, last
    public void addFirst(String data){
        Node newNode = new Node(data);
        if( head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    //add - last
    public void addLast(String data){
        Node newNode = new Node(data);
        if( head == null){
            head = newNode;
            return;
        }
        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
        currNode.next = newNode;
    }

    //print list
    public void printList(){
        if(head == null){
            System.out.println("List is empty !");
            return;
        }
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    //delete first
    public void deletFirst(){
        if(head == null){
            System.out.println("The list is empty");
        }
        size--;
        head = head.next;
    }

    //delete last
    public void deleteLast(){
        if(head == null){
            System.out.println("The list is empty");
        }

        size--;
        if(head.next == null){
            head = null;
            return;
        }
        Node secondLast = head;
        Node lastNode = head.next;
        while(lastNode.next != null){
            lastNode = lastNode.next;
            secondLast = secondLast.next;
        }
        secondLast.next = null;
    }

    public int getSize(){
        return size;
    }

    public static void main(String[] args) {
        LinkedListOperation list = new LinkedListOperation();
        list.addFirst("is");
        list.addFirst("This");
        list.addLast("linked");
        list.addLast("list");

        list.printList();

        list.deletFirst();
        list.printList();

        list.deleteLast();
        list.printList();

        System.out.println( list.getSize());
    }


}
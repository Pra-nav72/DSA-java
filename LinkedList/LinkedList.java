class Node{
    int data;
    Node next;

    public Node(int data){
        this.data = data;
        this.next = null;
    }
}


public class LinkedList {

    Node head;

    // insert
    public void insert(int data){
        Node newNode = new Node(data);

        //head node
        if(head == null){
            head = newNode;
            System.out.println("head inserted");
            return;
        }
        
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        System.out.println("inserted");
    }


    // remove(in-between)
    public void remove(int value){
        if (head==null) {
            System.out.println("listi is empty");
            return;
        }
        Node current  = head;
        while (current.next != null) {
            if (current.next.data == value) {
                current.next = current.next.next;
            }
            current = current.next;
        }
    }

    // display
    public void display(){
        //empty
        if(head==null){
            System.out.println("list is empty");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.data + "--->");
            current = current.next;
        }
        System.out.println("null");
    }



    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.insert(12);
        ll.insert(132);
        ll.insert(1324);
        ll.display();
        ll.remove(1324);
        ll.display();
    }
}
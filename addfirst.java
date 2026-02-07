public class addfirst {
    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addfirst(int data) {
        //create new node
        Node newnode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newnode;
            return;
        }
        //newnode.next=head
        newnode.next = head;
        //step3
        head = newnode;

    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;

        }
        System.out.println("null");
    }

    public static void main(String args[]) {
        addfirst ll = new addfirst();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.print();
    }
}

public class DLL {
    public static class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addfirst(int data) {
        Node newnode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
        newnode.prev = null;
    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public void addlast(int data) {
        Node newnode = new Node(data);
        size++;
        if (head == null) {
            addfirst(data);
            return;
        }
        tail.next = newnode;
        newnode.prev = tail;
        newnode.next = null;
        tail = newnode;
    }

    public int removefirst() {
        if (head == null) {
            return Integer.MIN_VALUE;

        }
        if (head.next == null) {
            int val = head.data;
            head = tail = null;
            return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        return val;
    }

    public int removelast() {
        if (head == null) {
            return Integer.MIN_VALUE;

        }
        if (head.next == null) {
            int val = head.data;
            head = tail = null;
            return val;
        }
        Node temp=head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        int val = tail.data;
        temp.next = null;
        tail = temp;
        return val;

    }

    public static void main(String[] args) {
        DLL ll = new DLL();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addfirst(4);
        ll.addfirst(5);
        ll.print();
        ll.addlast(6);
        ll.addlast(7);
        ll.print();
        ll.removefirst();
        ll.print();
        ll.removelast();
        ll.print();
    }
}

public class removelast {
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
        Node newnode = new Node(data);
        if (head == null) {
            head = tail = newnode;
            size++;
            return;
        }
        newnode.next = head;
        head = newnode;
        size++;
    }

    public int removelast() {
        if (head == null) {
            return Integer.MIN_VALUE;

        }
        if (head.next == null) {
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        Node prev = head;
        while (prev.next.next != null) {
            prev = prev.next;

        }
        int val = tail.data;
        prev.next = null;
        tail = prev;
        size--;
        return val;

    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
        System.out.println("size is:"+size);
    }

    public static void main(String[] args) {
        removelast ll = new removelast();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.print();
        ll.removelast();
        ll.print();
    }
}

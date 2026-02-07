public class size {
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
        size++;
        if (head == null) {
            head = tail = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
    }

    public void addlast(int data) {
        Node newnode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newnode;
            return;
        }
        tail.next = newnode;
        tail = newnode;
    }

    public void addmiddle(int idx, int data) {
        Node newnode = new Node(data);
        size++;
        if (idx == 0) {
            addfirst(data);
            return;
        }
        int i = 0;
        Node prev = head;
        while (i < idx - 1) {
            prev = prev.next;
            i++;
        }
        newnode.next = prev.next;
        prev.next = newnode;

    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
        System.out.println(size);
    }


    public static void main(String[] args) {
        size ll = new size();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addlast(5);
        ll.addlast(8);
        ll.addmiddle(2, 4);
        ll.print();

    }
}

public class removemiddle {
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

    public int removefirst() {
        size--;
        if (head.next == null) {
            int val = head.data;
            head = tail = null;

            return val;

        }
        int val = head.data;
        head = head.next;
        return val;


    }

    public int removemiddle(int idx) {
        if (idx == 0) {
            removefirst();
        }
        Node prev = head;
        int i = 0;
        while (i < idx - 1) {
            prev = prev.next;
            i++;

        }
        int val = prev.next.data;
        prev.next = prev.next.next;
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
        //System.out.println(size);
    }

    public static void main(String[] args) {
        removemiddle ll = new removemiddle();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.print();
        System.out.println(ll.removemiddle(1));
        ll.print();
    }
}


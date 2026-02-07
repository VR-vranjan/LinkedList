public class removefirst {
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
        if (head == null) {
            return Integer.MIN_VALUE;

        }
        if (head.next == null) {
            int value = head.data;
            head = tail = null;
            size--;
            return value;

        }
        int value = head.data;
        head = head.next;
        size--;
        return value;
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
        removefirst ll = new removefirst();
         ll.addfirst(2);
        ll.addfirst(1);
        ll.addfirst(3);
        ll.print();
        System.out.println(ll.removefirst());
        //ll.removefirst();
        ll.print();


    }
}

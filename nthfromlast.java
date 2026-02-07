public class nthfromlast {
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

    public int deletenthfromlast(int i) {
        if (i == size) {//that is head
            int val = head.data;
            head = head.next;
            return val;
        }
        Node prev = head;
        int j = 1;
        while (j < size - i) {//prev
            prev = prev.next;
            j++;
        }
        int val = prev.next.data;
        prev.next = prev.next.next;
        return val;
    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        nthfromlast ll = new nthfromlast();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addfirst(4);
        ll.print();
        System.out.println(ll.deletenthfromlast(2));
        ll.print();
    }
}


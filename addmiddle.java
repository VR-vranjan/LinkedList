public class addmiddle {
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

    public void addmiddle(int index, int data) {
        //newnode
        Node newnode = new Node(data);
        size++;
        if (index == 0) {
            addfirst(data);
            return;
        }
        Node prev = head;
        int i = 0;
        while (i < index-1) {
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
    }

    public static void main(String[] args) {
        addmiddle ll = new addmiddle();
        ll.addmiddle(0, 1);
        ll.addfirst(3);
        ll.addfirst(2);
        ll.addmiddle(2, 6);
        ll.print();
        
    }
}

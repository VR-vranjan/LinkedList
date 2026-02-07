public class floydcycle {
    public static class Node {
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

    // public void print() {
    //     Node temp = head;
    //     while (temp != null) {
    //         System.out.print(temp.data + "->");
    //         temp = temp.next;

    //     }
    //     System.out.println("null");
    // }

    public boolean cycle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
        
        
    }

    public static void main(String[] args) {
        floydcycle ll = new floydcycle();
        ll.head = new Node(1);
        ll.head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head;
        //ll.print();
        System.out.println(ll.cycle());

    }
}

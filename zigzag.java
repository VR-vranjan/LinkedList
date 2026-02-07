public class zigzag {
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


    //midnode
    public Node mid(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    //zigzag
    public void zigzag() {
        //midnode
        Node midnode = mid(head);

        //reverse
        Node curr = midnode.next;
        midnode.next = null;
        Node prev = null;
        Node next;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }

        Node rhead = prev;
        Node lhead = head;
        Node nextL;
        Node nextR;
        while (rhead != null && lhead != null) {
            nextL = lhead.next;
            lhead.next = rhead;
            nextR = rhead.next;
            rhead.next = nextL;
            lhead = nextL;
            rhead = nextR;
        }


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
        zigzag ll = new zigzag();
        ll.head = new Node(1);
        ll.head.next = new Node(2);
        ll.head.next.next = new Node(3);
        ll.head.next.next.next = new Node(4);
        ll.head.next.next.next.next = new Node(5);
        ll.print();
        ll.zigzag();
        ll.print();

    }
}

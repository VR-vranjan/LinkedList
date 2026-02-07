public class creation {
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

    public static void main(String[] args) {
        creation cr = new creation();
        cr.head = new Node(1);
        cr.head.next = new Node(2);
        cr.head.next.next = new Node(3);

    }
}
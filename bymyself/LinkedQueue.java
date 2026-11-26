package bymyself;

public class LinkedQueue {

    private static class Node{
        int data;
        Node next;
        Node(int data){ this.data = data;}

        private Node head;
        private Node tail;

        public boolean isEmpty() {return head == null;}

        public void enqueue(int x) {
            Node n = new Node(x);
            if(head==null){
                head = n;
                tail = n;
            } else{
                tail.next = n;
                tail = n;
            }
        }

        static void main(String[] args) {
            LinkedQueue q = new LinkedQueue();
        }
    }
}

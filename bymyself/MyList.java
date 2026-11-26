package bymyself;


public class MyList {

    public static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    private Node head;
    private Node tail;
    public Node getHead(){return head;}

    public void addFirst(int x){
        Node n = new Node(x);
        if(head == null){
            head = n;
            tail = n;
        } else{
            n.next = head;
            head = n;
        }
    }

    public void print(){
        Node curr = head;
        while (curr != null){
            System.out.print(curr.data + ", ");
            curr = curr.next;
        }
        System.out.println();
    }

    public boolean removeFirstOccurrence(int x){
        if(head == null){
            return false;
        }

        if(head.data == x){
            head = head.next;
            if(head == null){
                tail = null;
            }
            return true;
        }

        Node prev = head;
        Node curr = head.next;

        while(curr!=null){
            if(curr.data == x){
                prev.next = curr.next;
                if(curr == tail){
                    tail = prev;
                }
                return true;
            }
            prev = curr;
            curr=curr.next;
        }
        return false;
    }

    public void reverse(){

    }

    public void addLast(int x){
        Node n = new Node(x);

        while (n!=null){
            if(n.next!=null){
                n = n.next;
            }
        }
    }

    public int sum (Node head){
        int sum=0;
        while (head!=null){
            sum+= head.data;
            head=head.next;
        }
        return sum;
    }

    public int countOf(Node head, int x){
        int counter = 0;
        while (head!=null){
            if(head.data==x){
                head = head.next;
                counter++;
            }else {
                head = head.next;
            }
        }
        return counter;
    }

    public static Node middle(Node head){
        if(head==null){
            throw new NullPointerException();
        }
        Node fast = head;
        Node slow = head;

        while (fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }
        return slow;
    }

    static void main(String[] args) {
        MyList myIntList = new MyList();

        myIntList.addFirst(5);
        myIntList.addFirst(3);
        myIntList.addFirst(7);
        myIntList.addFirst(1);
        myIntList.addLast(8);

        myIntList.print();

        Node middle = middle(myIntList.getHead());
        System.out.println(middle.data);
    }

}

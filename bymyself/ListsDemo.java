package bymyself;

import javax.swing.*;
import java.util.LinkedList;

public class ListsDemo<AnyType extends Comparable<? super AnyType>> {
    private int theSize = 0;
    private Node<AnyType> beginMarker;
    private Node<AnyType> endMarker;


    private static class Node<AnyType>{
        public AnyType data;
        public Node<AnyType> next;
        public Node<AnyType> prev;

        public Node(AnyType data, Node<AnyType> next, Node<AnyType> prev){
            this.data = data;
            this.next = next;
            this.prev = prev;
        }

    }
    public AnyType findMid(){
        if(isEmpty()) return null;

        Node<AnyType> fast = beginMarker.next;
        Node<AnyType> slow = beginMarker.next;

        while (fast != endMarker && fast.next != endMarker){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }

    public boolean isEmpty(){
        return theSize==0;
    }

    static void main(String[] args) {
        ListsDemo<String> linkedList = new ListsDemo<>();

//        linkedList.add("Arda");
//        linkedList.add("Baris");
//        linkedList.add("Yagiz");
//        linkedList.add("Adil");
//        linkedList.add("Kadir");

    }

}
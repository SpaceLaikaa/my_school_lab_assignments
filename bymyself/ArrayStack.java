package bymyself;

import java.util.EmptyStackException;
import java.util.Stack;

public class ArrayStack <AnyType>{
    private AnyType[] arr;
    private int top = -1;

    public ArrayStack(int capacity){
        if (capacity <= 0){
            throw new IllegalArgumentException("Capacity must be positive");
        }
        arr = (AnyType[]) new Object[capacity];
        top = -1;
    }

    public boolean isEmpty(){ return top == -1;}
    public boolean isFull(){return top == arr.length-1;}

    public void push(AnyType value){
        top++;
        arr[top] = value;
    }

    public void pop(){
        arr[top] = null;
        top--;
    }

    public AnyType top(){
        if(isEmpty()){
            throw  new EmptyStackException();
        }
        return arr[top];
    }

    public AnyType topAndPop(){
        if(isEmpty()){
            throw  new EmptyStackException();
        }
        AnyType temp = arr[top];
        arr[top] = null;
        top--;
        return temp;
    }

    static void main(String[] args) {
        ArrayStack<Integer> s = new ArrayStack<>(3);
    }
}

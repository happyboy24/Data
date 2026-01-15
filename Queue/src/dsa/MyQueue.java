package dsa;

public class MyQueue {
    private String[] elements;
    private int front;
    private int rear;
    private int size;
    private static final int CAPACITY = 5;

    public boolean isEmpty() {
        return size == 0;
    }
    public boolean isFull (){
        return size == CAPACITY;
    }
    public int total() {
        return size;
    }
    public void enqueue(String element) {

    }
}
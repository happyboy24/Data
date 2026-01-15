package dsa;

public class MyQueue {
    private String[] elements;
    private int front;
    private int rear;
    private int size;
    private static final int CAPACITY = 5;


    public MyQueue() {
        elements = new String[CAPACITY];
        front = 0;
        rear = -1;
        size = 0;
    }


    public void enqueue(String item) {
        if (isFull()) {
            throw new RuntimeException("Queue is full");
        }
        rear = (rear + 1) % CAPACITY;
        elements[rear] = item;
        size++;
    }


    public String dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        String item = elements[front];
        elements[front] = null;
        front = (front + 1) % CAPACITY;
        size--;
        return item;
    }


    public String peak() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return elements[front];
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public boolean isFull() {
        return size == CAPACITY;
    }

    public int total() {
        return size;
    }
}
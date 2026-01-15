package dsa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestMyQueue {
    MyQueue myqueue;

    @BeforeEach
    void setUp() {

        myqueue = new MyQueue();
    }

    @Test
    public void testThatQueueIsEmpty() {
        MyQueue queue = new MyQueue();
        assertEquals(0, queue.total());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testThatQueueCanAddItem() {
        MyQueue queue = new MyQueue();
        queue.enqueue("Haliya");
        assertEquals(1, queue.total());
        assertFalse(queue.isEmpty());
    }

    @Test
    public void testThatQueueCanAddTwoItem() {
        MyQueue queue = new MyQueue();
        queue.enqueue("Haliya");
        queue.enqueue("Leonard");
        assertEquals(2, queue.total());
        assertFalse(queue.isEmpty());
    }

    @Test
    public void testThatQueueCanRemoveItem() {
        MyQueue queue = new MyQueue();
        queue.enqueue("Haliya");
        queue.enqueue("Leonard");
        queue.dequeue();
        assertEquals(1, queue.total());
        assertEquals("Leonard", queue.peak());
    }

    @Test
    public void testThatQueueCanCheckFrontItem() {
        MyQueue queue = new MyQueue();
        queue.enqueue("Haliya");
        queue.enqueue("Leonard");
        assertEquals("Haliya", queue.peak());
    }

    @Test
    public void testThatQueueIsFull() {
        MyQueue queue = new MyQueue();
        queue.enqueue("Haliya");
        queue.enqueue("Femi");
        queue.enqueue("Cassy");
        queue.enqueue("Dotun");
        queue.enqueue("Hope");

        assertTrue(queue.isFull());
        assertEquals(5, queue.total());


        assertThrows(RuntimeException.class, () -> queue.enqueue("Extra"));
    }
}
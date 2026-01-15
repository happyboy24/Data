package dsa;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestMyStack {
    MyStack stack;
    @BeforeEach
        void setup() {
        stack = new MyStack();
        }


    @Test
    public void testIsEmpty() {
        MyStack mystack = new MyStack();
        mystack.isEmpty();
        Assertions.assertTrue(mystack.empty);
    }

    @Test
    public void testIsNotEmpty() {
        MyStack mystack = new MyStack();
        mystack.isEmpty();
        Assertions.assertTrue(mystack.empty);

        mystack.isNotEmpty();
        Assertions.assertFalse(mystack.empty);
    }

    @Test
    public void testIsFull() {
        MyStack mystack = new MyStack();
        mystack.isNotEmpty();
        Assertions.assertFalse(mystack.empty);

        mystack.isFull();
        Assertions.assertFalse(mystack.empty);
    }

    @Test
    public void testPushOneElement() {
        MyStack mystack = new MyStack();
        mystack.pushOneElement();
        Assertions.assertEquals("Godson", mystack.stack[0]);

    }

    @Test
    public void testPushMoreElement() {
        MyStack mystack = new MyStack();
        mystack.pushMoreElement();
        Assertions.assertEquals("Gloria", mystack.stack[1]);
        Assertions.assertEquals("Stanley", mystack.stack[2]);

    }
    @Test
    public void testPopElement() {
        MyStack mystack = new MyStack();
        mystack.pop();
        assertNull(mystack.stack[2]);
    }

    @Test
    public void testPeekElement() {
        MyStack mystack = new MyStack();
        mystack.peek();
        assertFalse(Boolean.parseBoolean(mystack.stack[2]));
        Assertions.assertEquals("Stanley", mystack.stack[2]);
    }


}
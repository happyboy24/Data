package dsa;

import java.util.Arrays;
import java.util.Objects;

//import static java.lang.Integer.parseInt;

public class MyStack {
    public boolean empty;
    String[] stack;
    int highest;



    public boolean empty() {
        return empty;
    }
    public String[] stack() {
        return stack;
    }
    public int highest() {
        return highest;
    }


    public void isEmpty() {
        empty = true;
    }

    public void isNotEmpty() {
        empty = false;
    }

    public void isFull() {
        empty = false;
    }

    public void pushOneElement() {
        stack = new String[3];
        stack [0]= "Godson";
        empty = false;
    }

    public void pushMoreElement() {
        empty = false;
        stack = new String[3];
        stack[1] = "Gloria";
        stack[2] = "Stanley";
    }

    public void pop() {
        stack = new String[3];
        stack[0] = "Godson";
        stack[1] = "Gloria";
        stack[2] = "Stanley";

        stack[stack.length - 1] = null;

        empty = false;

    }

    public void peek() {
        stack = new String[3];
        stack[0] = "Godson";
        stack[1] = "Gloria";
        stack[2] = "Stanley";

        for (String s : stack) {
            if (Objects.equals(s, stack[stack.length - 1])) {
                System.out.println(s);
                System.out.println(Arrays.toString(stack));
            }
        }
        empty = false;
    }


}
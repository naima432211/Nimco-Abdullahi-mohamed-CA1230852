import java.util.Arrays;

import java.util.EmptyStackException;

public class ArrayStack<T> {

    private T[] stack;

    private int top;

    private static final int INITIAL_CAPACITY = 3;

    public ArrayStack() {
        this(INITIAL_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ArrayStack(int capacity) {
        stack = (T[]) new Object[capacity];
        top = 0;
    }

    public int size() {
        return top;
    }

    public void push(T item) {
        if (top >= stack.length) {
            expandArray();
        }
        stack[top++] = item;
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T item = stack[--top];
        stack[top] = null;
        return item;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack[top - 1];
    }

    public boolean isEmpty() {
        return top == 0;
    }

    private void expandArray() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }
}


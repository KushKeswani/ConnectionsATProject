package Unit4Stacks.INter;



import java.util.ArrayList;


public class ArrayListStack implements MyStack {
    private ArrayList<Object> stack;

    public ArrayListStack() {
        stack = new ArrayList<>();
    }

    
    public Object push(Object item) {
        stack.add(item);
        return item;
    }

    public Object pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return stack.remove(stack.size() - 1);
    }

    public Object peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return stack.get(stack.size() - 1);
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    public int size() {
        return stack.size();
    }

    public int search(Object item) {
        int index = stack.lastIndexOf(item);
        if (index == -1) {
            return -1;
        }
        return stack.size() - index;
    }
        public String toString() {
        return stack.toString();    
    }
}
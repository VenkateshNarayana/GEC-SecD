package finalpack;

public final class Stack {
    private final static int MAX = 5;
    private final static int stack[] = new int[MAX];
    private static int top = -1;// stack is empty

    // operations - push,pop,peek,display,isEmpty,isFull
    public static boolean isEmpty() {
        return (top == -1);
    }

    public static boolean isFull() {
        return (top == MAX - 1);
    }

    public static void push(int value) {
        if (!isFull()) {
            stack[++top] = value;
        } else {
            System.out.printf("\nStack is FULL!!!");
        }

    }

    public static int pop() {
        if (!isEmpty()) {
            int popItem = stack[top--];
            return popItem;
        } else {
            System.out.printf("\nStack is EMPTY!!!!");
            return -1;
        }

    }

    public static void display() {
        System.out.printf("\nMyStack[");
        for (int i = top; i >= 0; i--) {
            System.out.printf("<-%d", stack[i]);
        }
        System.out.printf("]");
    }

}

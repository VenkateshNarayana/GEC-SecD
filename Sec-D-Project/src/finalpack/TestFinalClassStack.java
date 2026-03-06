package finalpack;

import finalpack.Stack;

public class TestFinalClassStack {
    public static void main(String[] args) {
        Stack.push(20);
        Stack.display();
        Stack.push(40);
        Stack.display();
        Stack.push(60);
        Stack.display();
        Stack.push(80);
        Stack.display();
        Stack.push(100);
        Stack.display();
        Stack.push(120); // this will show FULL
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop();
        Stack.display();
        Stack.pop(); // this will show EMPTY STACK
        Stack.display();

    }
}

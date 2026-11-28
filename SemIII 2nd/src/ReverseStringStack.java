public class ReverseStringStack {

    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
        }
    }

    static class Stack {
        Node top;

        void push(char ch) {
            Node newNode = new Node(ch);
            newNode.next = top;
            top = newNode;
        }

        char pop() {
            if (top == null)
                return '\0';

            char ch = top.data;
            top = top.next;
            return ch;
        }

        boolean isEmpty() {
            return top == null;
        }
    }

    public static void main(String[] args) {
        String str = "HELLO";

        Stack stack = new Stack();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        String reversed = "";

        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversed);
    }
}
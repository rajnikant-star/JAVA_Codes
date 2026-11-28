public class PalindromeCheckStack {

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
            char ch = top.data;
            top = top.next;
            return ch;
        }
    }

    public static void main(String[] args) {

        String str = "MADAM";

        Stack stack = new Stack();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        String reversed = "";

        for (int i = 0; i < str.length(); i++) {
            reversed += stack.pop();
        }

        if (str.equals(reversed))
            System.out.println(str + " is a Palindrome");
        else
            System.out.println(str + " is not a Palindrome");
    }
}
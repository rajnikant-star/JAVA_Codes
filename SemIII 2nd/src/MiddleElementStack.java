public class MiddleElementStack {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static class Stack {
        Node top;
        int size = 0;

        void push(int data) {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
            size++;
        }

        int findMiddle() {

            if (top == null) {
                return -1;
            }

            Node temp = top;

            int mid = size / 2;

            for (int i = 0; i < mid; i++) {
                temp = temp.next;
            }

            return temp.data;
        }

        void display() {
            Node temp = top;

            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.print("Stack Elements: ");
        stack.display();

        System.out.println("Middle Element: " + stack.findMiddle());
    }
}
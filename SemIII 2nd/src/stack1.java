public class stack1 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    static class Stack {
        private Node top;
        private int size;

        public void push(int data) {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
            size++;
            System.out.println(data + " inserted");
        }

        public int pop() {
            if (isEmpty()) {
                System.out.println("Stack Underflow");
                return -1;
            }

            int value = top.data;
            top = top.next;
            size--;
            System.out.println(value + " removed");
            return value;
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("Stack is Empty");
                return -1;
            }
            return top.data;
        }

        public boolean isEmpty() {
            return top == null;
        }

        public int size() {
            return size;
        }

        public void display() {
            Node temp = top;

            while (temp != null) {
                System.out.print(temp.data);
                if (temp.next != null) {
                    System.out.print(" -> ");
                }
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

        stack.display();

        System.out.println("Peek: " + stack.peek());

        stack.pop();

        stack.display();

        System.out.println("Size: " + stack.size());

        System.out.println("isEmpty: " + stack.isEmpty());

        stack.pop();
        stack.pop();

        System.out.println("isEmpty: " + stack.isEmpty());

        stack.pop();
    }
}
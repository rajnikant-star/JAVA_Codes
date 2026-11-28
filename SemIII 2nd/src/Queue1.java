public class Queue1 {
    public class main {
        int[] a;
        int front, rear, max;

        main(int size) {
            max = size;
            a = new int[max];
            front = rear = -1;
        }

        void enQueue(int ele) {
            if (rear == max - 1) {
                System.out.println("queue is full");
                return;
            }
            if (front == -1) {
                front = 0;
            }

            rear++;
            a[rear] = ele;
        }

        void deQueue() {
            if (front == -1) {
                System.out.println("queue is empty");
                return;
            }
            System.out.println("deleted element is " + a[front]);
            if (front == rear) {
                front = rear = -1;
                return;
            }
            front++;

        }

        void display() {
            if (front == -1) {
                System.out.println("queue is empty");
                return;
            }
            for (int i = front; i <= rear; i++) {
                System.out.print(a[i] + " ");
            }
        }
    }

        public static void main(String[] args) {
//            main m1=new main(5);
//            m1.enQueue(1);
//            m1.enQueue(2);
//            m1.enQueue(3);
//            m1.display();
//            m1.deQueue();
//            m1.display();
    }
}

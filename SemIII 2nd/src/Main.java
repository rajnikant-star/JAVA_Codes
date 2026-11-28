import java.util.Scanner;

class Que1 {
    int[] queue;
    int front, rear, size;

    Que1(int size) {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = -1;
    }

    // Enqueue operation
    void enqueue(int element) {
        if (rear == size - 1) {
            System.out.println("Queue Overflow");
            return;
        }
        queue[++rear] = element;
    }

    // Display queue elements
    void display() {
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Que1 q = new Que1(N);

        for (int i = 0; i < N; i++) {
            int element = sc.nextInt();
            q.enqueue(element);
        }

        q.display();

        sc.close();
    }
}
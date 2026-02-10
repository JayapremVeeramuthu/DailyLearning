package queue;

public class circular_Queue {
    int[] circular = new int[5];
    int front = -1;
    int rear = -1;
    

    void enqueue(int data) {
        
        if (front == (rear + 1) % size) {
            System.out.println("Queue is Full");
        
        }

       
        if (front == -1) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % size;
        }

        circular[rear] = data;
    }

    void dequeue() {
        
        if (front == -1) {
            System.out.println("Queue is Empty");
            
        }

        
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }

    void display() {
        if (front == -1) {
            System.out.println("Queue is Empty");
            return;
        }

        int i = front;
        while (true) {
            System.out.println(circular[i]);
            if (i == rear)
                break;
            i = (i + 1) % size;
        }
    }

    public static void main(String[] args) {
        circular_Queue q = new circular_Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.display();
    }
}
package Queue;

public class QueueImp {
    int arr[] = new int[5];
    int size;
    int front;
    int rear;

    // Insert element
    public void enQueue(int data) {

        if (rear == arr.length) {
            System.out.println("Queue is Full");
            return;
        }

        arr[rear] = data;
        rear++;
        size++;
    }

    // Display elements
    public void show() {

        if (size == 0) {
            System.out.println("Queue is Empty");
            return;
        }

        for (int i = front; i < rear; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    // Delete element
    public void deQueue() {

        if (size == 0) {
            System.out.println("Queue is Empty");
            return;
        }
        int data = arr[front];
        front++;
        size--;

        System.out.println("Removed Element: " + data);
    }

    public static void main(String[] args) {

        QueueImp q1 = new QueueImp();

        q1.enQueue(10);
        q1.enQueue(20);
        q1.enQueue(30);
        q1.enQueue(40);
        q1.enQueue(50);
        q1.enQueue(60);

        q1.show();

        q1.deQueue();

        q1.show();
    }

}

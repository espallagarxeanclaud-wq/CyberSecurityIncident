
public class CustomQueue {

    private Alert[] queue;
    private int front;
    private int rear;
    private int count;
    private int capacity;

    // Constructor
    public CustomQueue(int capacity) {
        this.capacity = capacity;
        queue = new Alert[capacity];
        front = 0;
        rear = -1;
        count = 0;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Get the number of alerts in the queue
    public int getCount() {
        return count;
}

    // Check if queue is full
    public boolean isFull() {
        return count == capacity;
    }

    // Add alert to queue
    public void enqueue(Alert alert) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot add alert.");
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = alert;
        count++;

        System.out.println("Alert added to queue successfully.");
    }

    // Remove and return the front alert
    public Alert dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot remove alert.");
            return null;
        }

        Alert removedAlert = queue[front];
        queue[front] = null;
        front = (front + 1) % capacity;
        count--;

        return removedAlert;
    }

    // View the front alert
    public Alert peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty. No alert to display.");
            return null;
        }

        return queue[front];
    }

    // Display all alerts in the queue
    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("\nAlerts in Queue:");

        for (int i = 0; i < count; i++) {
            int index = (front + i) % capacity;
            System.out.println("--------------------");
            System.out.println(queue[index]);
        }
    }
}

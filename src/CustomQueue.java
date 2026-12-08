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
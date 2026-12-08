
public class MinHeap {

    private Alert[] heap;
    private int size;
    private int capacity;

    // Constructor
    public MinHeap(int capacity) {
        this.capacity = capacity;
        heap = new Alert[capacity];
        size = 0;
    }

    // Check if heap is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Check if heap is full
    public boolean isFull() {
        return size == capacity;
    }

    // Get parent index
    private int parent(int index) {
        return (index - 1) / 2;
    }

    // Get left child index
    private int leftChild(int index) {
        return (2 * index) + 1;
    }

    // Get right child index
    private int rightChild(int index) {
        return (2 * index) + 2;
    }

    // Compare alert severity
    private int getPriority(Alert alert) {
        String severity = alert.getSeverity();

        if (severity.equalsIgnoreCase("Critical")) {
            return 1;
        } else if (severity.equalsIgnoreCase("High")) {
            return 2;
        } else if (severity.equalsIgnoreCase("Medium")) {
            return 3;
        } else {
            return 4;
        }
    }

    // Swap two alerts
    private void swap(int first, int second) {
        Alert temp = heap[first];
        heap[first] = heap[second];
        heap[second] = temp;
    }

    // Insert an alert into the heap
    public void insert(Alert alert) {
        if (isFull()) {
            System.out.println("Heap is full. Cannot add alert.");
            return;
        }

        heap[size] = alert;
        int current = size;
        size++;

        while (current > 0 &&
               getPriority(heap[current]) < getPriority(heap[parent(current)])) {

            swap(current, parent(current));
            current = parent(current);
        }

        System.out.println("Alert added to Min Heap successfully.");
    }

    // Remove the highest-priority alert
    public Alert extractMin() {
        if (isEmpty()) {
            System.out.println("Heap is empty. Cannot remove alert.");
            return null;
        }

        Alert minAlert = heap[0];

        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;

        int current = 0;

        while (leftChild(current) < size) {

            int smallerChild = leftChild(current);
            int right = rightChild(current);

            if (right < size &&
                getPriority(heap[right]) < getPriority(heap[smallerChild])) {

                smallerChild = right;
            }

            if (getPriority(heap[current]) <= getPriority(heap[smallerChild])) {
                break;
            }

            swap(current, smallerChild);
            current = smallerChild;
        }

        return minAlert;
    }

    // View the highest-priority alert
    public Alert peek() {
        if (isEmpty()) {
            System.out.println("Heap is empty. No alert to display.");
            return null;
        }

        return heap[0];
    }

    // Display all alerts in the heap
    public void displayHeap() {
        if (isEmpty()) {
            System.out.println("Heap is empty.");
            return;
        }

        System.out.println("\nAlerts in Min Heap:");

        for (int i = 0; i < size; i++) {
            System.out.println("--------------------");
            heap[i].displayAlert();
        }
    }

    // Get the number of alerts
    public int getSize() {
        return size;
    }
}


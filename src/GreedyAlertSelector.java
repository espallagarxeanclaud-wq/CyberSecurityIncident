public class GreedyAlertSelector {

    private MinHeap alertHeap;

    // Constructor
    public GreedyAlertSelector(int capacity) {
        alertHeap = new MinHeap(capacity);
    }

    // Add an alert for prioritization
    public void addAlert(Alert alert) {
        alertHeap.insert(alert);
    }

    // Select the highest-priority alert
    public Alert selectNextAlert() {
        if (alertHeap.isEmpty()) {
            System.out.println("No alerts available for selection.");
            return null;
        }

        return alertHeap.extractMin();
    }

    // View the next alert to be selected
    public Alert viewNextAlert() {
        if (alertHeap.isEmpty()) {
            System.out.println("No alerts available.");
            return null;
        }

        return alertHeap.peek();
    }

    // Display all available alerts
    public void displayAlerts() {
        alertHeap.displayHeap();
    }

    // Check if there are alerts available
    public boolean hasAlerts() {
        return !alertHeap.isEmpty();
    }

    // Get the number of available alerts
    public int getAlertCount() {
        return alertHeap.getSize();
    }
}


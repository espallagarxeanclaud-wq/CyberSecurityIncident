public class CustomLinkedList {
    private Node head;
    private int size;

    private class Node {
        String date;
        String event;
        Node next;

        Node(String date, String event) {
            this.date = date;
            this.event = event;
            this.next = null;
        }
    }

    public CustomLinkedList() {
        head = null;
        size = 0;
    }

    public void addEvent(String date, String event) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Event date cannot be null or empty.");
        }

        if (event == null || event.trim().isEmpty()) {
            throw new IllegalArgumentException("Event description cannot be null or empty.");
        }

        String cleanDate = date.trim();
        String cleanEvent = event.trim();
        Node newNode = new Node(cleanDate, cleanEvent);
        
        if (head == null || cleanDate.compareTo(head.date) < 0) {
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }

        Node current = head;

        while (current.next != null &&
               cleanDate.compareTo(current.next.date) >= 0) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    public boolean containsEvent(String event) {
        if (event == null) {
            return false;
        }

        String cleanEvent = event.trim();
        Node current = head;

        while (current != null) {
            if (current.event.equalsIgnoreCase(cleanEvent)) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    public boolean removeEvent(String event) {
        if (event == null || head == null) {
            return false;
        }

        String cleanEvent = event.trim();

        if (head.event.equalsIgnoreCase(cleanEvent)) {
            head = head.next;
            size--;
            return true;
        }
        
        Node current = head;

        while (current.next != null) {
            if (current.next.event.equalsIgnoreCase(cleanEvent)) {
                current.next = current.next.next;
                size--;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        if (head == null) {
            return "No timeline events found.");
        }

        StringBuilder result = new StringBuilder();
        Node current = head;

        while (current != null) {
            result.append(current.date)
                  .append(" - ")
                  .append(current.event)
                  .append("\n");

            current = current.next;
        }

        return result.toString();
    }
}

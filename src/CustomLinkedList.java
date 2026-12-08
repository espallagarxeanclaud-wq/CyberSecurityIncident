import java.util.ArrayList;
import java.util.Collections;

public class CustomLinkedList {

    private Node head;

    private class Node {
        String event;
        String date;
        Node next;

        Node(String event, String date) {
            this.event = event;
            this.date = date;
            this.next = null;
        }
    }

    // Add event in chronological order
    public void addEvent(String event, String date) {
        Node newNode = new Node(event, date);

        if (head == null || date.compareTo(head.date) < 0) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null &&
               date.compareTo(current.next.date) >= 0) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    // Display all timeline events
    public void displayEvents() {
        Node current = head;

        if (current == null) {
            System.out.println("No timeline events found.");
            return;
        }

        System.out.println("Incident Timeline:");

        while (current != null) {
            System.out.println(current.date + " - " + current.event);
            current = current.next;
        }
    }
}

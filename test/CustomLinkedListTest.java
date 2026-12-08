public class CustomLinkedListTest {
    public static void main(String[] args) {
        testAddEvents();
        testChronologicalOrder();
        testSearchEvent();
        testRemoveEvent();
        testInvalidEvent();
        testEmptyList();

        System.out.println("All CustomLinkedList tests passed.");
    }

    private static void testAddEvents() {
        CustomLinkedList timeline = new CustomLinkedList();

        timeline.addEvent("2026-12-08 10:00", "Incident reported");
        timeline.addEvent("2026-12-08 10:15", "Investigation started");

        if (timeline.getSize() != 2) {
            throw new AssertionError("Timeline should contain two events.");
        }

        System.out.println("PASS: Add timeline events test.");
    }

    private static void testChronologicalOrder() {
        CustomLinkedList timeline = new CustomLinkedList();

        timeline.addEvent("2026-12-08 11:00", "Third event");
        timeline.addEvent("2026-12-08 09:00", "First event");
        timeline.addEvent("2026-12-08 10:00", "Second event");

        String result = timeline.toString();

        if (!result.contains("09:00 - First event")) {
            throw new AssertionError("Timeline should display the first event first.");
        }

        if (!result.contains("10:00 - Second event")) {
            throw new AssertionError("Timeline should display the second event second.");
        }

        if (!result.contains("11:00 - Third event")) {
            throw new AssertionError("Timeline should display the third event last.");
        }

        System.out.println("PASS: Chronological order test.");
    }

    private static void testSearchEvent() {
        CustomLinkedList timeline = new CustomLinkedList();

        timeline.addEvent("2026-12-08 10:00", "Incident reported");

        if (!timeline.containsEvent("Incident reported")) {
            throw new AssertionError("Timeline should contain the searched event.");
        }

        if (timeline.containsEvent("Unknown event")) {
            throw new AssertionError("Timeline should not contain an unknown event.");
        }

        System.out.println("PASS: Search timeline event test.");
    }

    private static void testRemoveEvent() {
        CustomLinkedList timeline = new CustomLinkedList();

        timeline.addEvent("2026-12-08 10:00", "Incident reported");
        timeline.addEvent("2026-12-08 10:15", "Investigation started");

        if (!timeline.removeEvent("Incident reported")) {
            throw new AssertionError("Timeline should remove an existing event.");
        }

        if (timeline.getSize() != 1) {
            throw new AssertionError("Timeline should contain one event after removal.");
        }

        if (timeline.removeEvent("Unknown event")) {
            throw new AssertionError("Timeline should not remove an unknown event.");
        }

        System.out.println("PASS: Remove timeline event test.");
    }

    private static void testInvalidEvent() {
        CustomLinkedList timeline = new CustomLinkedList();
        boolean errorCaught = false;

        try {
            timeline.addEvent("", "Incident reported");
        } catch (IllegalArgumentException error) {
            errorCaught = true;
        }

        if (!errorCaught) {
            throw new AssertionError("Adding an empty event date should fail.");
        }

        errorCaught = false;

        try {
            timeline.addEvent("2026-12-08 10:00", "");
        } catch (IllegalArgumentException error) {
            errorCaught = true;
        }

        if (!errorCaught) {
            throw new AssertionError("Adding an empty event description should fail.");
        }

        System.out.println("PASS: Invalid timeline event test.");
    }

    private static void testEmptyList() {
        CustomLinkedList timeline = new CustomLinkedList();

        if (!timeline.isEmpty()) {
            throw new AssertionError("A new timeline should be empty.");
        }

        if (timeline.getSize() != 0) {
            throw new AssertionError("A new timeline should have zero events.");
        }

        if (timeline.removeEvent("Incident reported")) {
            throw new AssertionError("Removing from an empty timeline should fail.");
        }

        System.out.println("PASS: Empty timeline test.");
    }
}

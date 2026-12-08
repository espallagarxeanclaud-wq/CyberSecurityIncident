import java.util.ArrayList;

public class SearchAlgorithmsTest {
    public static void main(String[] args) {
        testSequentialSearch();
        testIterativeBinarySearch();
        testRecursiveBinarySearch();
        testDuplicateIncidentIds();
        testSingleIncident();
        testEmptyAndNullIncidents();

        System.out.println("All SearchAlgorithms tests passed.");
    }

    private static ArrayList<Incident> createIncidents(String[] incidentIds) {
        ArrayList<Incident> incidents = new ArrayList<>();

        for (int i = 0; i < incidentIds.length; i++) {
            incidents.add(new Incident(
                    incidentIds[i],
                    "Incident " + (i + 1),
                    "Open",
                    3,
                    "Analyst"
            ));
        }

        return incidents;
    }

    private static void testSequentialSearch() {
        ArrayList<Incident> incidents = createIncidents(
                new String[]{"INC1", "INC2", "INC3", "INC4", "INC5"}
        );

        if (SearchAlgorithms.sequentialSearchByIncidentId(incidents, "INC1") != 0) {
            throw new AssertionError("Sequential search should find INC1 at index 0.");
        }

        if (SearchAlgorithms.sequentialSearchByIncidentId(incidents, "INC4") != 3) {
            throw new AssertionError("Sequential search should find INC4 at index 3.");
        }

        if (SearchAlgorithms.sequentialSearchByIncidentId(incidents, "INC5") != 4) {
            throw new AssertionError("Sequential search should find INC5 at index 4.");
        }

        if (SearchAlgorithms.sequentialSearchByIncidentId(incidents, "INC99") != -1) {
            throw new AssertionError("Sequential search should return -1 for a missing ID.");
        }

        System.out.println("PASS: Sequential search test.");
    }

    private static void testIterativeBinarySearch() {
        ArrayList<Incident> incidents = createIncidents(
                new String[]{"INC1", "INC2", "INC3", "INC4", "INC5", "INC6", "INC7"}
        );

        if (SearchAlgorithms.iterativeBinarySearchByIncidentId(incidents, "INC1") != 0) {
            throw new AssertionError("Iterative binary search should find INC1 at index 0.");
        }

        if (SearchAlgorithms.iterativeBinarySearchByIncidentId(incidents, "INC4") != 3) {
            throw new AssertionError("Iterative binary search should find INC4 at index 3.");
        }

        if (SearchAlgorithms.iterativeBinarySearchByIncidentId(incidents, "INC7") != 6) {
            throw new AssertionError("Iterative binary search should find INC7 at index 6.");
        }

        if (SearchAlgorithms.iterativeBinarySearchByIncidentId(incidents, "INC99") != -1) {
            throw new AssertionError("Iterative binary search should return -1 for a missing ID.");
        }

        System.out.println("PASS: Iterative binary search test.");
    }

    private static void testRecursiveBinarySearch() {
        ArrayList<Incident> incidents = createIncidents(
                new String[]{"INC1", "INC2", "INC3", "INC4", "INC5", "INC6", "INC7"}
        );

        int result = SearchAlgorithms.recursiveBinarySearchByIncidentId(
                incidents,
                "INC1",
                0,
                incidents.size() - 1
        );

        if (result != 0) {
            throw new AssertionError("Recursive binary search should find INC1 at index 0.");
        }

        result = SearchAlgorithms.recursiveBinarySearchByIncidentId(
                incidents,
                "INC4",
                0,
                incidents.size() - 1
        );

        if (result != 3) {
            throw new AssertionError("Recursive binary search should find INC4 at index 3.");
        }

        result = SearchAlgorithms.recursiveBinarySearchByIncidentId(
                incidents,
                "INC7",
                0,
                incidents.size() - 1
        );

        if (result != 6) {
            throw new AssertionError("Recursive binary search should find INC7 at index 6.");
        }

        result = SearchAlgorithms.recursiveBinarySearchByIncidentId(
                incidents,
                "INC99",
                0,
                incidents.size() - 1
        );

        if (result != -1) {
            throw new AssertionError("Recursive binary search should return -1 for a missing ID.");
        }

        System.out.println("PASS: Recursive binary search test.");
    }

    private static void testDuplicateIncidentIds() {
        ArrayList<Incident> incidents = createIncidents(
                new String[]{"INC1", "INC2", "INC2", "INC3", "INC4"}
        );

        int sequentialResult = SearchAlgorithms.sequentialSearchByIncidentId(
                incidents,
                "INC2"
        );

        if (sequentialResult != 1) {
            throw new AssertionError("Sequential search should find the first duplicate ID.");
        }

        System.out.println("PASS: Duplicate incident ID test.");
    }

    private static void testSingleIncident() {
        ArrayList<Incident> incidents = createIncidents(new String[]{"INC1"});

        if (SearchAlgorithms.sequentialSearchByIncidentId(incidents, "INC1") != 0) {
            throw new AssertionError("Sequential search should find the only incident.");
        }

        if (SearchAlgorithms.sequentialSearchByIncidentId(incidents, "INC2") != -1) {
            throw new AssertionError("Sequential search should return -1 for a missing ID.");
        }

        if (SearchAlgorithms.iterativeBinarySearchByIncidentId(incidents, "INC1") != 0) {
            throw new AssertionError("Iterative binary search should find the only incident.");
        }

        if (SearchAlgorithms.recursiveBinarySearchByIncidentId(
                incidents,
                "INC1",
                0,
                0
        ) != 0) {
            throw new AssertionError("Recursive binary search should find the only incident.");
        }

        System.out.println("PASS: Single-incident search test.");
    }

    private static void testEmptyAndNullIncidents() {
        ArrayList<Incident> emptyIncidents = new ArrayList<>();

        if (SearchAlgorithms.sequentialSearchByIncidentId(emptyIncidents, "INC1") != -1) {
            throw new AssertionError("Sequential search should return -1 for an empty list.");
        }

        if (SearchAlgorithms.iterativeBinarySearchByIncidentId(emptyIncidents, "INC1") != -1) {
            throw new AssertionError("Iterative binary search should return -1 for an empty list.");
        }

        if (SearchAlgorithms.recursiveBinarySearchByIncidentId(
                emptyIncidents,
                "INC1",
                0,
                -1
        ) != -1) {
            throw new AssertionError("Recursive binary search should return -1 for an empty list.");
        }

        if (SearchAlgorithms.sequentialSearchByIncidentId(null, "INC1") != -1) {
            throw new AssertionError("Sequential search should return -1 for a null list.");
        }

        if (SearchAlgorithms.iterativeBinarySearchByIncidentId(null, "INC1") != -1) {
            throw new AssertionError("Iterative binary search should return -1 for a null list.");
        }

        System.out.println("PASS: Empty and null incident search test.");
    }
}

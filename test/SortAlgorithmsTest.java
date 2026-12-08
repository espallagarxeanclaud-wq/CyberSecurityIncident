import java.util.ArrayList;
import java.util.Arrays;

public class SortAlgorithmsTest {
    public static void main(String[] args) {
        testNormalData();
        testEmptyData();
        testSingleIncident();
        testDuplicateSeverity();
        testReverseSortedData();

        System.out.println("All SortAlgorithms tests passed.");
    }

    private static ArrayList<Incident> createIncidents(int[] severities) {
        ArrayList<Incident> incidents = new ArrayList<>();

        for (int i = 0; i < severities.length; i++) {
            incidents.add(new Incident(
                    "INC" + (i + 1),
                    "Incident " + (i + 1),
                    "Open",
                    severities[i],
                    "Analyst"
            ));
        }

        return incidents;
    }

    private static void verifySorted(ArrayList<Incident> incidents, String sortName) {
        for (int i = 0; i < incidents.size() - 1; i++) {
            if (incidents.get(i).getSeverity() <
                    incidents.get(i + 1).getSeverity()) {
                throw new AssertionError(sortName + " did not sort correctly.");
            }
        }
    }

    private static void testNormalData() {
        ArrayList<Incident> incidents = createIncidents(new int[]{3, 1, 5, 2, 4});

        SortAlgorithms.bubbleSortBySeverity(incidents);
        verifySorted(incidents, "Bubble Sort");

        incidents = createIncidents(new int[]{3, 1, 5, 2, 4});
        SortAlgorithms.selectionSortBySeverity(incidents);
        verifySorted(incidents, "Selection Sort");

        incidents = createIncidents(new int[]{3, 1, 5, 2, 4});
        SortAlgorithms.insertionSortBySeverity(incidents);
        verifySorted(incidents, "Insertion Sort");

        incidents = createIncidents(new int[]{3, 1, 5, 2, 4});
        SortAlgorithms.mergeSortBySeverity(incidents, 0, incidents.size() - 1);
        verifySorted(incidents, "Merge Sort");

        incidents = createIncidents(new int[]{3, 1, 5, 2, 4});
        SortAlgorithms.quickSortBySeverity(incidents, 0, incidents.size() - 1);
        verifySorted(incidents, "Quick Sort");

        System.out.println("PASS: Normal data sorting test.");
    }

    private static void testEmptyData() {
        ArrayList<Incident> incidents = createIncidents(new int[]{});

        SortAlgorithms.bubbleSortBySeverity(incidents);
        SortAlgorithms.selectionSortBySeverity(incidents);
        SortAlgorithms.insertionSortBySeverity(incidents);
        SortAlgorithms.mergeSortBySeverity(incidents, 0, incidents.size() - 1);
        SortAlgorithms.quickSortBySeverity(incidents, 0, incidents.size() - 1);

        if (!incidents.isEmpty()) {
            throw new AssertionError("Empty incident list should remain empty.");
        }

        System.out.println("PASS: Empty data sorting test.");
    }

    private static void testSingleIncident() {
        ArrayList<Incident> incidents = createIncidents(new int[]{3});

        SortAlgorithms.bubbleSortBySeverity(incidents);
        SortAlgorithms.selectionSortBySeverity(incidents);
        SortAlgorithms.insertionSortBySeverity(incidents);
        SortAlgorithms.mergeSortBySeverity(incidents, 0, incidents.size() - 1);
        SortAlgorithms.quickSortBySeverity(incidents, 0, incidents.size() - 1);

        if (incidents.size() != 1) {
            throw new AssertionError("Single-incident list should remain unchanged.");
        }

        System.out.println("PASS: Single-incident sorting test.");
    }

    private static void testDuplicateSeverity() {
        ArrayList<Incident> incidents = createIncidents(new int[]{4, 2, 4, 1, 2});

        SortAlgorithms.bubbleSortBySeverity(incidents);
        verifySorted(incidents, "Bubble Sort with duplicates");

        incidents = createIncidents(new int[]{4, 2, 4, 1, 2});
        SortAlgorithms.selectionSortBySeverity(incidents);
        verifySorted(incidents, "Selection Sort with duplicates");

        incidents = createIncidents(new int[]{4, 2, 4, 1, 2});
        SortAlgorithms.insertionSortBySeverity(incidents);
        verifySorted(incidents, "Insertion Sort with duplicates");

        incidents = createIncidents(new int[]{4, 2, 4, 1, 2});
        SortAlgorithms.mergeSortBySeverity(incidents, 0, incidents.size() - 1);
        verifySorted(incidents, "Merge Sort with duplicates");

        incidents = createIncidents(new int[]{4, 2, 4, 1, 2});
        SortAlgorithms.quickSortBySeverity(incidents, 0, incidents.size() - 1);
        verifySorted(incidents, "Quick Sort with duplicates");

        System.out.println("PASS: Duplicate-severity sorting test.");
    }

    private static void testReverseSortedData() {
        ArrayList<Incident> incidents = createIncidents(new int[]{1, 2, 3, 4, 5});

        SortAlgorithms.bubbleSortBySeverity(incidents);
        verifySorted(incidents, "Bubble Sort on reverse-sorted data");

        incidents = createIncidents(new int[]{1, 2, 3, 4, 5});
        SortAlgorithms.selectionSortBySeverity(incidents);
        verifySorted(incidents, "Selection Sort on reverse-sorted data");

        incidents = createIncidents(new int[]{1, 2, 3, 4, 5});
        SortAlgorithms.insertionSortBySeverity(incidents);
        verifySorted(incidents, "Insertion Sort on reverse-sorted data");

        incidents = createIncidents(new int[]{1, 2, 3, 4, 5});
        SortAlgorithms.mergeSortBySeverity(incidents, 0, incidents.size() - 1);
        verifySorted(incidents, "Merge Sort on reverse-sorted data");

        incidents = createIncidents(new int[]{1, 2, 3, 4, 5});
        SortAlgorithms.quickSortBySeverity(incidents, 0, incidents.size() - 1);
        verifySorted(incidents, "Quick Sort on reverse-sorted data");

        System.out.println("PASS: Reverse-sorted data test.");
    }
}

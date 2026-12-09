import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Random;

public class IncidentBenchmark {

    private static final int[] SIZES = {100, 500, 1000};
    private static final int WARMUP = 5;
    private static final int TRIALS = 11;
    private static long sink = 0;

    interface Trial { long run(); }
    interface Sorter { void sort(ArrayList<Incident> list); }
    interface Searcher { int find(ArrayList<Incident> list, String id); }

    public static void main(String[] args) {
        System.out.println("=== MEMBER 3 BENCHMARK: Incident Management ===");
        System.out.println("Median of " + TRIALS + " trials after " + WARMUP + " warm-up runs\n");

        System.out.println("Table 1: Linked list and BST (total ms for n operations)");
        System.out.printf("%-6s | %-14s | %-14s | %-18s | %-18s%n",
                "n", "LL Insert", "LL Remove", "BST Insert (rand)", "BST Insert (sorted)");
        for (int n : SIZES) {
            String[] dates = new String[n];
            String[] events = new String[n];
            for (int i = 0; i < n; i++) {
                dates[i] = String.format("2026-%06d", i);
                events[i] = "Event " + i;
            }
            ArrayList<Incident> shuffled = createIncidents(n, true);
            ArrayList<Incident> ordered = createIncidents(n, false);

            double llInsert = medianMs(() -> linkedListInsert(dates, events));
            double llRemove = medianMs(() -> linkedListRemove(dates, events));
            double bstRand = medianMs(() -> bstInsert(shuffled));
            double bstSorted = medianMs(() -> bstInsert(ordered));

            System.out.printf("%-6d | %-14.3f | %-14.3f | %-18.3f | %-18.3f%n",
                    n, llInsert, llRemove, bstRand, bstSorted);
        }

        System.out.println("\nTable 2: Sorting by severity (ms)");
        System.out.printf("%-6s | %-10s | %-10s | %-10s | %-10s | %-10s%n",
                "n", "Bubble", "Selection", "Insertion", "Merge", "Quick");
        for (int n : SIZES) {
            ArrayList<Incident> base = createIncidents(n, true);
            double bubble = medianMs(() -> sortTrial(base, SortAlgorithms::bubbleSortBySeverity));
            double selection = medianMs(() -> sortTrial(base, SortAlgorithms::selectionSortBySeverity));
            double insertion = medianMs(() -> sortTrial(base, SortAlgorithms::insertionSortBySeverity));
            double merge = medianMs(() -> sortTrial(base,
                    l -> SortAlgorithms.mergeSortBySeverity(l, 0, l.size() - 1)));
            double quick = medianMs(() -> sortTrial(base,
                    l -> SortAlgorithms.quickSortBySeverity(l, 0, l.size() - 1)));

            System.out.printf("%-6d | %-10.3f | %-10.3f | %-10.3f | %-10.3f | %-10.3f%n",
                    n, bubble, selection, insertion, merge, quick);
        }

        System.out.println("\nTable 3: Searching by incident ID (average ns per search)");
        System.out.printf("%-6s | %-12s | %-14s | %-14s | %-12s%n",
                "n", "Sequential", "Iter. Binary", "Recur. Binary", "BST Search");
        for (int n : SIZES) {
            ArrayList<Incident> sortedById = createIncidents(n, false);
            ArrayList<Incident> shuffled = createIncidents(n, true);
            String[] ids = new String[n];
            for (int i = 0; i < n; i++) ids[i] = sortedById.get(i).getIncidentId();

            double seq = perSearchNs(medianMs(() -> searchTrial(sortedById, ids,
                    SearchAlgorithms::sequentialSearchByIncidentId)), n);
            double iter = perSearchNs(medianMs(() -> searchTrial(sortedById, ids,
                    SearchAlgorithms::iterativeBinarySearchByIncidentId)), n);
            double rec = perSearchNs(medianMs(() -> searchTrial(sortedById, ids,
                    (l, id) -> SearchAlgorithms.recursiveBinarySearchByIncidentId(
                            l, id, 0, l.size() - 1))), n);
            double bst = perSearchNs(medianMs(() -> bstSearch(shuffled, ids)), n);

            System.out.printf("%-6d | %-12.1f | %-14.1f | %-14.1f | %-12.1f%n",
                    n, seq, iter, rec, bst);
        }

        System.out.println("\n(check value: " + sink + ")");
    }

    static double medianMs(Trial trial) {
        for (int i = 0; i < WARMUP; i++) trial.run();
        long[] results = new long[TRIALS];
        for (int i = 0; i < TRIALS; i++) results[i] = trial.run();
        Arrays.sort(results);
        return results[TRIALS / 2] / 1_000_000.0;
    }

    static double perSearchNs(double totalMs, int n) {
        return totalMs * 1_000_000.0 / n;
    }

    static ArrayList<Incident> createIncidents(int n, boolean shuffled) {
        Random random = new Random(42);
        ArrayList<Incident> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new Incident(String.format("INC-%05d", i), "Title " + i,
                    "Open", random.nextInt(5) + 1, "Analyst"));
        }
        if (shuffled) Collections.shuffle(list, new Random(7));
        return list;
    }

    static long linkedListInsert(String[] dates, String[] events) {
        CustomLinkedList list = new CustomLinkedList();
        long start = System.nanoTime();
        for (int i = 0; i < dates.length; i++) list.addEvent(dates[i], events[i]);
        long end = System.nanoTime();
        sink += list.getSize();
        return end - start;
    }

    static long linkedListRemove(String[] dates, String[] events) {
        CustomLinkedList list = new CustomLinkedList();
        for (int i = 0; i < dates.length; i++) list.addEvent(dates[i], events[i]);
        long start = System.nanoTime();
        for (int i = events.length - 1; i >= 0; i--) {
            if (!list.removeEvent(events[i])) throw new IllegalStateException("Remove failed");
        }
        long end = System.nanoTime();
        sink += list.getSize();
        return end - start;
    }

    static long bstInsert(ArrayList<Incident> incidents) {
        BinarySearchTree tree = new BinarySearchTree();
        long start = System.nanoTime();
        for (Incident incident : incidents) tree.insert(incident);
        long end = System.nanoTime();
        sink += tree.getSize();
        return end - start;
    }

    static long bstSearch(ArrayList<Incident> incidents, String[] ids) {
        BinarySearchTree tree = new BinarySearchTree();
        for (Incident incident : incidents) tree.insert(incident);
        int found = 0;
        long start = System.nanoTime();
        for (String id : ids) {
            if (tree.getIncident(id) != null) found++;
        }
        long end = System.nanoTime();
        if (found != ids.length) throw new IllegalStateException("BST search failed");
        sink += found;
        return end - start;
    }

    static long sortTrial(ArrayList<Incident> base, Sorter sorter) {
        ArrayList<Incident> copy = new ArrayList<>(base);
        long start = System.nanoTime();
        sorter.sort(copy);
        long end = System.nanoTime();
        for (int i = 1; i < copy.size(); i++) {
            if (copy.get(i - 1).getSeverity() < copy.get(i).getSeverity()) {
                throw new IllegalStateException("List not sorted");
            }
        }
        sink += copy.get(0).getSeverity();
        return end - start;
    }

    static long searchTrial(ArrayList<Incident> list, String[] ids, Searcher searcher) {
        int found = 0;
        long start = System.nanoTime();
        for (String id : ids) {
            if (searcher.find(list, id) >= 0) found++;
        }
        long end = System.nanoTime();
        if (found != ids.length) throw new IllegalStateException("Search failed");
        sink += found;
        return end - start;
    }
}

public class BinarySearchTreeTest {
    public static void main(String[] args) {
        testInsertAndSearch();
        testGetIncident();
        testDuplicateIncident();
        testMissingIncident();
        testEmptyTree();
        testNullIncident();

        System.out.println("All BinarySearchTree tests passed.");
    }

    private static Incident createIncident(String incidentId) {
        return new Incident(
                incidentId,
                "Incident " + incidentId,
                "Open",
                3,
                "Analyst"
        );
    }

    private static void testInsertAndSearch() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(createIncident("INC5"));
        tree.insert(createIncident("INC2"));
        tree.insert(createIncident("INC8"));
        tree.insert(createIncident("INC1"));

        if (!tree.search("INC5")) {
            throw new AssertionError("Tree should contain INC5.");
        }

        if (!tree.search("INC2")) {
            throw new AssertionError("Tree should contain INC2.");
        }

        if (!tree.search("INC8")) {
            throw new AssertionError("Tree should contain INC8.");
        }

        if (!tree.search("INC1")) {
            throw new AssertionError("Tree should contain INC1.");
        }

        if (tree.getSize() != 4) {
            throw new AssertionError("Tree should contain four incidents.");
        }

        System.out.println("PASS: Insert and search test.");
    }

    private static void testGetIncident() {
        BinarySearchTree tree = new BinarySearchTree();
        Incident incident = createIncident("INC3");

        tree.insert(incident);

        Incident foundIncident = tree.getIncident("INC3");

        if (foundIncident == null) {
            throw new AssertionError("Tree should return the incident for INC3.");
        }

        if (!foundIncident.getIncidentId().equals("INC3")) {
            throw new AssertionError("Tree should return the correct incident.");
        }

        System.out.println("PASS: Get incident test.");
    }

    private static void testDuplicateIncident() {
        BinarySearchTree tree = new BinarySearchTree();
        boolean errorCaught = false;

        tree.insert(createIncident("INC1"));

        try {
            tree.insert(createIncident("INC1"));
        } catch (IllegalArgumentException error) {
            errorCaught = true;
        }

        if (!errorCaught) {
            throw new AssertionError("Tree should reject duplicate incident IDs.");
        }

        System.out.println("PASS: Duplicate incident test.");
    }

    private static void testMissingIncident() {
        BinarySearchTree tree = new BinarySearchTree();

        tree.insert(createIncident("INC1"));

        if (tree.search("INC99")) {
            throw new AssertionError("Tree should not contain a missing incident.");
        }

        if (tree.getIncident("INC99") != null) {
            throw new AssertionError("Tree should return null for a missing incident.");
        }

        System.out.println("PASS: Missing incident test.");
    }

    private static void testEmptyTree() {
        BinarySearchTree tree = new BinarySearchTree();

        if (!tree.isEmpty()) {
            throw new AssertionError("A new tree should be empty.");
        }

        if (tree.getSize() != 0) {
            throw new AssertionError("A new tree should have zero incidents.");
        }

        if (tree.search("INC1")) {
            throw new AssertionError("An empty tree should not contain an incident.");
        }

        System.out.println("PASS: Empty tree test.");
    }

    private static void testNullIncident() {
        BinarySearchTree tree = new BinarySearchTree();
        boolean errorCaught = false;

        try {
            tree.insert(null);
        } catch (IllegalArgumentException error) {
            errorCaught = true;
        }

        if (!errorCaught) {
            throw new AssertionError("Tree should reject a null incident.");
        }

        if (tree.search(null)) {
            throw new AssertionError("Tree should not find a null incident ID.");
        }

        System.out.println("PASS: Null incident test.");
    }
}

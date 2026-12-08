public class SearchAlgorithmsTest {

    @Test
    public void testSequentialSearch() {
        int[] data = {10, 20, 30, 40, 50, 60};

        assertEquals(0, SearchAlgorithms.sequentialSearch(data, 10));
        assertEquals(3, SearchAlgorithms.sequentialSearch(data, 40));
        assertEquals(5, SearchAlgorithms.sequentialSearch(data, 60));
        assertEquals(-1, SearchAlgorithms.sequentialSearch(data, 99));
        assertEquals(-1, SearchAlgorithms.sequentialSearch(new int[]{}, 10));
    }

    @Test
    public void testIterativeBinarySearch() {
        int[] data = {10, 20, 30, 40, 50, 60, 70};

        assertEquals(0, SearchAlgorithms.binarySearch(data, 10));
        assertEquals(3, SearchAlgorithms.binarySearch(data, 40));
        assertEquals(6, SearchAlgorithms.binarySearch(data, 70));
        assertEquals(-1, SearchAlgorithms.binarySearch(data, 99));
        assertEquals(-1, SearchAlgorithms.binarySearch(new int[]{}, 10));
    }

    @Test
    public void testRecursiveBinarySearch() {
        int[] data = {5, 15, 25, 35, 45, 55, 65};

        assertEquals(0, SearchAlgorithms.recursiveBinarySearch(data, 5, 0, data.length - 1));
        assertEquals(3, SearchAlgorithms.recursiveBinarySearch(data, 35, 0, data.length - 1));
        assertEquals(6, SearchAlgorithms.recursiveBinarySearch(data, 65, 0, data.length - 1));
        assertEquals(-1, SearchAlgorithms.recursiveBinarySearch(data, 99, 0, data.length - 1));
        assertEquals(-1, SearchAlgorithms.recursiveBinarySearch(data, 10, 0, data.length - 1));
    }

    @Test
    public void testDuplicateValues() {
        int[] data = {10, 20, 20, 20, 30, 40};

        assertTrue(SearchAlgorithms.sequentialSearch(data, 20) >= 0);
        assertTrue(SearchAlgorithms.binarySearch(data, 20) >= 0);
        assertTrue(SearchAlgorithms.recursiveBinarySearch(data, 20, 0, data.length - 1) >= 0);
    }

    @Test
    public void testSingleElementArray() {
        int[] data = {25};

        assertEquals(0, SearchAlgorithms.sequentialSearch(data, 25));
        assertEquals(-1, SearchAlgorithms.sequentialSearch(data, 50));

        assertEquals(0, SearchAlgorithms.binarySearch(data, 25));
        assertEquals(-1, SearchAlgorithms.binarySearch(data, 50));

        assertEquals(0, SearchAlgorithms.recursiveBinarySearch(data, 25, 0, 0));
        assertEquals(-1, SearchAlgorithms.recursiveBinarySearch(data, 50, 0, 0));
    }

    @Test
    public void testEmptyAndNullArrays() {
        int[] empty = {};

        assertEquals(-1, SearchAlgorithms.sequentialSearch(empty, 10));
        assertEquals(-1, SearchAlgorithms.binarySearch(empty, 10));
        assertEquals(-1, SearchAlgorithms.recursiveBinarySearch(empty, 10, 0, -1));

        assertEquals(-1, SearchAlgorithms.sequentialSearch(null, 10));
        assertEquals(-1, SearchAlgorithms.binarySearch(null, 10));
    }

    @Test
    public void testBoundaryValues() {
        int[] data = {-100, -50, 0, 50, 100};

        assertEquals(0, SearchAlgorithms.sequentialSearch(data, -100));
        assertEquals(4, SearchAlgorithms.sequentialSearch(data, 100));

        assertEquals(0, SearchAlgorithms.binarySearch(data, -100));
        assertEquals(4, SearchAlgorithms.binarySearch(data, 100));

        assertEquals(0, SearchAlgorithms.recursiveBinarySearch(data, -100, 0, 4));
        assertEquals(4, SearchAlgorithms.recursiveBinarySearch(data, 100, 0, 4));
    }
}

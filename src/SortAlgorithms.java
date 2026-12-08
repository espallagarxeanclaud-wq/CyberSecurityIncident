public class SortAlgorithmsTest {

    public static void main(String[] args) {
        int[][] tests = {
            {5, 2, 8, 1, 3},
            {},
            {4, 2, 4, 1, 2},
            {9, 8, 7, 6, 5}
        };

        String[] names = {
            "Normal Data",
            "Empty Data",
            "Duplicate Data",
            "Reverse-Sorted Data"
        };

        for (int i = 0; i < tests.length; i++) {
            System.out.println("\n" + names[i]);

            testSort("Bubble Sort", tests[i], 1);
            testSort("Selection Sort", tests[i], 2);
            testSort("Insertion Sort", tests[i], 3);
            testSort("Merge Sort", tests[i], 4);
            testSort("Quick Sort", tests[i], 5);
        }
    }

    static void testSort(String name, int[] data, int type) {
        int[] arr = Arrays.copyOf(data, data.length);

        switch (type) {
            case 1:
                SortAlgorithms.bubbleSort(arr);
                break;
            case 2:
                SortAlgorithms.selectionSort(arr);
                break;
            case 3:
                SortAlgorithms.insertionSort(arr);
                break;
            case 4:
                arr = SortAlgorithms.mergeSort(arr);
                break;
            case 5:
                SortAlgorithms.quickSort(arr);
                break;
        }

        System.out.println(name + ": " + Arrays.toString(arr));
    }
}

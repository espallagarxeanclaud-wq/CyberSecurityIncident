import java.util.*;

public class IncidentBenchmark {

    public static void main(String[] args) {
        int[] sizes = {100, 500, 1000};

        System.out.println("=== MEMBER 3 BENCHMARK: Sorting & Searching ===");
        System.out.println("Input Size | Bubble (ms) | Insertion (ms) | Selection (ms) | Merge (ms) | Quick (ms) | Sequential Search (ms) | Binary Search (ms)");
        System.out.println("-----------|-------------|----------------|----------------|------------|------------|------------------------|-------------------");

        for (int n : sizes) {
            int[] data = generateRandomArray(n);

            double bubble = timeSort(data, "bubble");
            double insertion = timeSort(data, "insertion");
            double selection = timeSort(data, "selection");
            double merge = timeSort(data, "merge");
            double quick = timeSort(data, "quick");

            int target = data[n / 2];
            double seq = timeSearch(data, target, "sequential");
            double bin = timeSearch(data, target, "binary");

            System.out.printf(
                "%-10d | %-11.3f | %-14.3f | %-14.3f | %-10.3f | %-10.3f | %-22.3f | %-17.3f%n",
                n, bubble, insertion, selection, merge, quick, seq, bin
            );
        }
    }

    static int[] generateRandomArray(int n) {
        Random rand = new Random(42);
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(100000);
        }
        return arr;
    }

    static double timeSort(int[] original, String algorithm) {
        int[] copy = Arrays.copyOf(original, original.length);
        long start = System.nanoTime();
        switch (algorithm) {
            case "bubble": bubbleSort(copy); break;
            case "insertion": insertionSort(copy); break;
            case "selection": selectionSort(copy); break;
            case "merge": mergeSort(copy, 0, copy.length - 1); break;
            case "quick": quickSort(copy, 0, copy.length - 1); break;
        }
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }

    static double timeSearch(int[] sortedData, int target, String algorithm) {
        long start = System.nanoTime();
        if (algorithm.equals("sequential")) {
            sequentialSearch(sortedData, target);
        } else {
            binarySearch(sortedData, target, 0, sortedData.length - 1);
        }
        long end = System.nanoTime();
        return (end - start) / 1_000_000.0;
    }

    // --- Sorting Algorithms ---

    static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }
    }

    static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // --- Searching Algorithms ---

    static int sequentialSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    static int binarySearch(int[] arr, int target, int low, int high) {
        if (low > high) return -1;
        int mid = (low + high) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) return binarySearch(arr, target, mid + 1, high);
        return binarySearch(arr, target, low, mid - 1);
    }
}

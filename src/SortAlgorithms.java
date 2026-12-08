import java.util.ArrayList;

public class SortAlgorithms {

    public static void bubbleSortBySeverity(ArrayList<Incident> incidents) {
        for (int i = 0; i < incidents.size() - 1; i++) {
            for (int j = 0; j < incidents.size() - 1 - i; j++) {
                Incident current = incidents.get(j);
                Incident next = incidents.get(j + 1);

                if (current.getSeverity() < next.getSeverity()) {
                    incidents.set(j, next);
                    incidents.set(j + 1, current);
                }
            }
        }
    }

    public static void selectionSortBySeverity(ArrayList<Incident> incidents) {
        for (int i = 0; i < incidents.size() - 1; i++) {
            int highestIndex = i;

            for (int j = i + 1; j < incidents.size(); j++) {
                if (incidents.get(j).getSeverity() >
                        incidents.get(highestIndex).getSeverity()) {
                    highestIndex = j;
                }
            }

            Incident temporary = incidents.get(i);
            incidents.set(i, incidents.get(highestIndex));
            incidents.set(highestIndex, temporary);
        }
    }

    public static void insertionSortBySeverity(ArrayList<Incident> incidents) {
        for (int i = 1; i < incidents.size(); i++) {
            Incident current = incidents.get(i);
            int j = i - 1;

            while (j >= 0 && incidents.get(j).getSeverity() < current.getSeverity()) {
                incidents.set(j + 1, incidents.get(j));
                j--;
            }

            incidents.set(j + 1, current);
        }
    }

    public static void mergeSortBySeverity(
            ArrayList<Incident> incidents,
            int left,
            int right
    ) {
        if (left < right) {
            int middle = (left + right) / 2;

            mergeSortBySeverity(incidents, left, middle);
            mergeSortBySeverity(incidents, middle + 1, right);
            mergeBySeverity(incidents, left, middle, right);
        }
    }

    private static void mergeBySeverity(
            ArrayList<Incident> incidents,
            int left,
            int middle,
            int right
    ) {
        ArrayList<Incident> leftList = new ArrayList<>();
        ArrayList<Incident> rightList = new ArrayList<>();

        for (int i = left; i <= middle; i++) {
            leftList.add(incidents.get(i));
        }

        for (int i = middle + 1; i <= right; i++) {
            rightList.add(incidents.get(i));
        }

        int leftIndex = 0;
        int rightIndex = 0;
        int currentIndex = left;

        while (leftIndex < leftList.size() && rightIndex < rightList.size()) {
            if (leftList.get(leftIndex).getSeverity() >=
                    rightList.get(rightIndex).getSeverity()) {
                incidents.set(currentIndex, leftList.get(leftIndex));
                leftIndex++;
            } else {
                incidents.set(currentIndex, rightList.get(rightIndex));
                rightIndex++;
            }

            currentIndex++;
        }

        while (leftIndex < leftList.size()) {
            incidents.set(currentIndex, leftList.get(leftIndex));
            leftIndex++;
            currentIndex++;
        }

        while (rightIndex < rightList.size()) {
            incidents.set(currentIndex, rightList.get(rightIndex));
            rightIndex++;
            currentIndex++;
        }
    }

    public static void quickSortBySeverity(
            ArrayList<Incident> incidents,
            int low,
            int high
    ) {
        if (low < high) {
            int partitionIndex = partitionBySeverity(incidents, low, high);

            quickSortBySeverity(incidents, low, partitionIndex - 1);
            quickSortBySeverity(incidents, partitionIndex + 1, high);
        }
    }

    private static int partitionBySeverity(
            ArrayList<Incident> incidents,
            int low,
            int high
    ) {
        Incident pivot = incidents.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (incidents.get(j).getSeverity() > pivot.getSeverity()) {
                i++;

                Incident temporary = incidents.get(i);
                incidents.set(i, incidents.get(j));
                incidents.set(j, temporary);
            }
        }

        Incident temporary = incidents.get(i + 1);
        incidents.set(i + 1, incidents.get(high));
        incidents.set(high, temporary);

        return i + 1;
    }
}

import java.util.ArrayList;

public class SearchAlgorithms {

    public static int sequentialSearchByIncidentId(
            ArrayList<Incident> incidents,
            String targetIncidentId
    ) {
        if (incidents == null || targetIncidentId == null) {
            return -1;
        }

        String cleanTarget = targetIncidentId.trim();

        for (int i = 0; i < incidents.size(); i++) {
            if (incidents.get(i).getIncidentId().equalsIgnoreCase(cleanTarget)) {
                return i;
            }
        }

        return -1;
    }

    public static int iterativeBinarySearchByIncidentId(
            ArrayList<Incident> incidents,
            String targetIncidentId
    ) {
        if (incidents == null || targetIncidentId == null) {
            return -1;
        }

        String cleanTarget = targetIncidentId.trim();
        int low = 0;
        int high = incidents.size() - 1;

        while (low <= high) {
            int middle = (low + high) / 2;
            String currentId = incidents.get(middle).getIncidentId();
            int comparison = currentId.compareToIgnoreCase(cleanTarget);

            if (comparison == 0) {
                return middle;
            } else if (comparison < 0) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return -1;
    }

    public static int recursiveBinarySearchByIncidentId(
            ArrayList<Incident> incidents,
            String targetIncidentId,
            int low,
            int high
    ) {
        if (incidents == null || targetIncidentId == null || low > high) {
            return -1;
        }

        int middle = (low + high) / 2;
        String currentId = incidents.get(middle).getIncidentId();
        int comparison = currentId.compareToIgnoreCase(targetIncidentId.trim());

        if (comparison == 0) {
            return middle;
        } else if (comparison < 0) {
            return recursiveBinarySearchByIncidentId(
                    incidents,
                    targetIncidentId,
                    middle + 1,
                    high
            );
        } else {
            return recursiveBinarySearchByIncidentId(
                    incidents,
                    targetIncidentId,
                    low,
                    middle - 1
            );
        }
    }
}

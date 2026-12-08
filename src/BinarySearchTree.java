public class BinarySearchTree {
    private class Node {
        String incidentId;
        Incident incident;
        Node left;
        Node right;

        Node(Incident incident) {
            this.incidentId = incident.getIncidentId();
            this.incident = incident;
        }
    }

    private Node root;
    private int size;

    public BinarySearchTree() {
        root = null;
        size = 0;
    }

    public void insert(Incident incident) {
        if (incident == null) {
            throw new IllegalArgumentException("Incident cannot be null.");
        }

        if (search(incident.getIncidentId())) {
            throw new IllegalArgumentException(
                    "An incident with this ID already exists."
            );
        }

        root = insertNode(root, incident);
        size++;
    }

    private Node insertNode(Node current, Incident incident) {
        if (current == null) {
            return new Node(incident);
        }

        int comparison = incident.getIncidentId()
                .compareToIgnoreCase(current.incidentId);

        if (comparison < 0) {
            current.left = insertNode(current.left, incident);
        } else {
            current.right = insertNode(current.right, incident);
        }

        return current;
    }

    public boolean search(String incidentId) {
        if (incidentId == null) {
            return false;
        }

        String cleanId = incidentId.trim();
        Node current = root;

        while (current != null) {
            int comparison = cleanId.compareToIgnoreCase(current.incidentId);

            if (comparison == 0) {
                return true;
            } else if (comparison < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return false;
    }

    public Incident getIncident(String incidentId) {
        if (incidentId == null) {
            return null;
        }

        String cleanId = incidentId.trim();
        Node current = root;

        while (current != null) {
            int comparison = cleanId.compareToIgnoreCase(current.incidentId);

            if (comparison == 0) {
                return current.incident;
            } else if (comparison < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

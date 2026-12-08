public class Incident {
    private String incidentId;
    private String title;
    private String status;
    private int severity;
    private String assignedAnalyst;
    private CustomLinkedList timeline;

    public Incident(String incidentId, String title, String status, 
                    int severity, String assignedAnalyst) {
        setIncidentId(incidentId);
        setTitle(title);
        setStatus(status);
        setSeverity(severity);
        setAssignedAnalyst(assignedAnalyst);
        this.timeline = new CustomLinkedList();
    }

    public String getIncidentId() {
        return incidentId;
    }

    public String getTitle() {
        return title;
    }

    public String getStatus() {
        return status;
    }

    public int getSeverity() {
        return severity;
    }

    public String getAssignedAnalyst() {
        return assignedAnalyst;
    }

    public CustomLinkedList getTimeline() {
        return timeline;
    }

    public void setIncidentId(String incidentId) {
        if (incidentId == null || incidentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Incident ID cannot be null or empty.");   
        }

        this.incidentId = incidentId.trim();
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Incident title cannot be null or empty.");   
        }

        this.title = title.trim();
    }

    public void setStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Incident status cannot be null or empty.");   
        }

        this.status = status.trim();
    }

    public void setSeverity(int severity) {
        if (severity < 1 || severity > 5) {
            throw new IllegalArgumentException("Severity must be between 1 and 5.");   
        }

        this.severity = severity;
    }

    public void setAssignedAnalyst(String assignedAnalyst) {
        if (assignedAnalyst == null || assignedAnalyst.trim().isEmpty()) {
            throw new IllegalArgumentException("Assigned analyst cannot be null or empty.");   
        }

        this.assignedAnalyst = assignedAnalyst.trim();
    }

    public void addTimelineEvent(String date, String event) {
        timeline.addEvent(date, event);  
    }

    @Override
    public String toString() {
        return "Incident ID: " + incidentId + "\n" +
               "Title: " + title + "\n" +
               "Status: " + status + "\n" +
               "Severity: " + severity + "\n" +
               "Assigned Analyst: " + assignedAnalyst + "\n" +
               "Timeline:\n" + timeline;
    }
}

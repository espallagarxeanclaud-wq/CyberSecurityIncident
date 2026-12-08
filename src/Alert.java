public class Alert {

    private int alertID;
    private String alertName;
    private String alertType;
    private String severity;
    private String description;
    private String status;

    // Constructor
    public Alert(int alertID, String alertName, String alertType,
                 String severity, String description, String status) {

        this.alertID = alertID;
        this.alertName = alertName;
        this.alertType = alertType;
        this.severity = severity;
        this.description = description;
        this.status = status;
    }

    // Getters
    public int getAlertID() {
        return alertID;
    }

    public String getAlertName() {
        return alertName;
    }

    public String getAlertType() {
        return alertType;
    }

    public String getSeverity() {
        return severity;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Display Alert Information
    public void displayAlert() {
        System.out.println("Alert ID: " + alertID);
        System.out.println("Alert Name: " + alertName);
        System.out.println("Alert Type: " + alertType);
        System.out.println("Severity: " + severity);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
    }
}


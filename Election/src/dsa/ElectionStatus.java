package dsa;

public enum ElectionStatus {
    PENDING("Pending"),
    VOID("Void"),
    NULLIFIED("Nullified"),
    INCONCLUSIVE("Inconclusive"),
    CANCELLED("Cancelled"),
    VALID("VAlid");

    private String description;
    private String name;

    ElectionStatus(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }


    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}


package models;

public enum ViolationType {
    SPEED_LIMIT("Speed Limit Violation"),
    SEATBELT("Seatbelt Violation");

    private final String displayName;

    ViolationType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

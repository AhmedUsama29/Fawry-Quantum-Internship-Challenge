package models;

import java.util.UUID;

public class Violation {
    private String id;
    private ViolationType type;
    private String description;
    private double fee;

    public Violation(ViolationType type, String description, double fee) {
        this.id = UUID.randomUUID().toString();
        this.type = type;
        this.description = description;
        this.fee = fee;
    }

    public String getId() {
        return id;
    }

    public ViolationType getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public double getFee() {
        return fee;
    }
}

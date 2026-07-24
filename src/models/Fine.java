package models;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Fine {
    private String id;
    private String plateNumber;
    private List<Violation> violations;

    public Fine(String plateNumber, List<Violation> violations) {
        this.id = UUID.randomUUID().toString();
        this.plateNumber = plateNumber;
        this.violations = violations;
    }

    public String getId() {
        return id;
    }

    public double getTotalFee() {
        double totalFee = 0;
        for (Violation violation : violations) {
            totalFee += violation.getFee();
        }
        return totalFee;
    }

    public void printFine() {
        StringBuilder sb = new StringBuilder();
        sb.append("Traffic fine for car : ").append(plateNumber).append(" \n");
        sb.append("Total amount: ").append(getTotalFee()).append(" EGP \n");
        sb.append("Violations: ");

        for (Violation v : violations) {
            sb.append("- ").append(v.getDescription()).append(" : ").append(v.getFee()).append(" EGP ");
        }

        System.out.println(sb.toString());
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public List<Violation> getViolations() {
        return Collections.unmodifiableList(violations);
    }
}

package services;

import interfaces.ITrafficRule;
import models.Fine;
import models.Observation;
import models.Violation;
import models.ViolationType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class QuantumRadar {
    private String id;
    private List<ITrafficRule> trafficRules;
    private List<Fine> fines;

    public QuantumRadar() {
        this.id = UUID.randomUUID().toString();
        this.trafficRules = new ArrayList<>();
        this.fines = new ArrayList<>();
    }

    public QuantumRadar(List<ITrafficRule> trafficRules) {
        this.id = UUID.randomUUID().toString();
        this.trafficRules = trafficRules != null ? trafficRules : new ArrayList<>();
        this.fines = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void addRule(ITrafficRule rule) {
        this.trafficRules.add(rule);
    }

    public void processObservation(Observation obs) {
        List<Violation> currentViolations = new ArrayList<>();

        for (ITrafficRule rule : trafficRules) {
            Violation violation = rule.checkRule(obs);

            if (violation != null) {
                currentViolations.add(violation);
            }
        }

        if (!currentViolations.isEmpty()) {
            Fine newFine = new Fine(obs.getPlateNumber(), currentViolations);
            this.fines.add(newFine);
            newFine.printFine();
        }
    }

    public List<Fine> getAllFines() {
        return Collections.unmodifiableList(fines);
    }

    public void printAllFines() {
        System.out.println("All Possible Fines: ");
        for (Fine fine : fines) {
            System.out.println("Plate: " + fine.getPlateNumber() + " | Total Amount: " + fine.getTotalFee() + " EGP");
        }
    }

    public Map<ViolationType, Integer> getViolationsCount() {
        Map<ViolationType, Integer> counts = new HashMap<>();

        for (Fine fine : fines) {
            for (Violation v : fine.getViolations()) {
                ViolationType type = v.getType();
                counts.put(type, counts.getOrDefault(type, 0) + 1);
            }
        }

        return counts;
    }

    public void printViolationsCount() {
        System.out.println("Violated Rules Count :");
        Map<ViolationType, Integer> counts = getViolationsCount();

        for (Map.Entry<ViolationType, Integer> entry : counts.entrySet()) {
            System.out.println(entry.getKey().getDisplayName() + " : " + entry.getValue() + " times");
        }
    }
}

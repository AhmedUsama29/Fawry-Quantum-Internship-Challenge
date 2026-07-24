package rules;

import interfaces.ITrafficRule;
import models.Observation;
import models.Violation;
import models.ViolationType;

public class SeatbeltRule implements ITrafficRule {
    private double fee;

    public SeatbeltRule(double fee) {
        this.fee = fee;
    }

    @Override
    public Violation checkRule(Observation observation) {
        if (!observation.isSeatbeltFastened()) {
            return new Violation(ViolationType.SEATBELT, "Seatbelt not fastened", fee);
        }
        return null;
    }
}

package rules;

import interfaces.ITrafficRule;
import models.CarType;
import models.Observation;
import models.Violation;
import models.ViolationType;

public class SpeedLimitRule implements ITrafficRule {
    private CarType carType;
    private int maxSpeed;
    private double fee;

    public SpeedLimitRule(CarType carType, int maxSpeed, double fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Violation checkRule(Observation observation) {
        if (observation.getCarType() == carType && observation.getSpeed() > maxSpeed) {
            String description = "speed of " + observation.getSpeed() + " exceeded max allowed " + maxSpeed;
            return new Violation(ViolationType.SPEED_LIMIT, description, fee);
        }
        return null;
    }
}

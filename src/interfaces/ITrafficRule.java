package interfaces;

import models.Observation;
import models.Violation;

public interface ITrafficRule {
    Violation checkRule(Observation observation);
}

import interfaces.ITrafficRule;
import models.CarType;
import models.Observation;
import rules.SeatbeltRule;
import rules.SpeedLimitRule;
import services.QuantumRadar;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        QuantumRadar radar = new QuantumRadar();

        radar.addRule(new SpeedLimitRule(CarType.TRUCK, 60, 300));
        radar.addRule(new SpeedLimitRule(CarType.PRIVATE, 80, 300));
        radar.addRule(new SeatbeltRule(100));

        System.out.println("Processing Observations :");

        Observation obs1 = new Observation("ABC1234", LocalDateTime.now(), CarType.PRIVATE, 94, false);
        radar.processObservation(obs1);

        System.out.println("==========================");

        Observation obs2 = new Observation("TRK5678", LocalDateTime.now(), CarType.TRUCK, 75, true);
        radar.processObservation(obs2);

        System.out.println("==========================");

        Observation obs3 = new Observation("BUS9999", LocalDateTime.now(), CarType.BUS, 50, true);
        radar.processObservation(obs3);

        System.out.println("==========================");

        System.out.println("Fines Summary : ");
        radar.printAllFines();

        System.out.println("==========================");

        System.out.println("Violations Count : ");
        radar.printViolationsCount();
    }
}
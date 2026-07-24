package models;

import java.time.LocalDateTime;
import java.util.UUID;

public class Observation {
    private String id;
    private String plateNumber;
    private LocalDateTime date;
    private CarType carType;
    private int speed;
    private boolean isSeatbeltFastened;

    public Observation(String plateNumber, LocalDateTime date, CarType carType, int speed, boolean isSeatbeltFastened) {
        this.id = UUID.randomUUID().toString();
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.isSeatbeltFastened = isSeatbeltFastened;
    }

    public String getId() {
        return id;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public CarType getCarType() {
        return carType;
    }

    public int getSpeed() {
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return isSeatbeltFastened;
    }
}

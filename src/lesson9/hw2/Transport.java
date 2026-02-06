package lesson9.hw2;

import java.util.Objects;

public class Transport {
    private final String type;
    private int speed;
    private int numberOfPassengers;
    private String fuelType;

    public Transport(String type, int speed, int numberOfPassengers, String fuelType) {
        this.type = type;
        this.speed = speed;
        this.numberOfPassengers = numberOfPassengers;
        this.fuelType = fuelType;
    }

    public void move() {

    }

    public void haveOfPassengers() {

    }

    public String getType() {
        return type;
    }

    public int getSpeed() {
        return speed;
    }

    public String getFuelType() {
        return fuelType;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    public String toString() {
        return String.format("Это %s. Он двигается со скоростью %d км/ч. Вмещает в себя %d пассажиров. Этому транспорту " +
                "необходимо %s", type, speed, numberOfPassengers, fuelType);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Transport transport = (Transport) o;
        return speed == transport.speed && numberOfPassengers == transport.numberOfPassengers && Objects.equals(type, transport.type) && Objects.equals(fuelType, transport.fuelType);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, speed, numberOfPassengers, fuelType);
    }
}

package lesson9.hw2;

public class Train extends Transport {
    public Train(String type, int speed, int numberOfPassengers, String fuelType) {
        super("Поезд", speed, numberOfPassengers, fuelType);
    }

    public void haveWagons() {
        System.out.println("Имеет вагоны");
    }

    public void knockingOnTheRails() {
        System.out.println("Громко стучит по рельсам");
    }

    @Override
    public void move() {
        System.out.println("Ездит по рельсам");
    }

    @Override
    public void haveOfPassengers() {
        System.out.println("Вмещает 100000 пассажиров");
    }
}

package lesson9.hw2;

public class Airplane extends Transport {
    public Airplane(String type, int speed, int numberOfPassengers, String fuelType) {
        super("Самолет", speed, numberOfPassengers, fuelType);
    }

    public void fly() {
        System.out.println("Летает высоко");
    }

    public void foldsLandingGear() {
        System.out.println("Складыввет шасси");
    }

    @Override
    public void move() {
        System.out.println("Летает по небу");
    }

    @Override
    public void haveOfPassengers() {
        System.out.println("Вмещает 500 пассажиров");
    }
}

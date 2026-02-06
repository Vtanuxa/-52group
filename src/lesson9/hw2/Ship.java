package lesson9.hw2;

public class Ship extends Transport {
    public Ship(String type, int speed, int numberOfPassengers, String fuelType) {
        super("Корабль", speed, numberOfPassengers, fuelType);
    }

    public void hasDeck() {
        System.out.println("Имеет палубу");
    }

    public void lowersAnchor() {
        System.out.println("Опускает якорь");
    }

    @Override
    public void move() {
        System.out.println("Идет по воде");
    }

    @Override
    public void haveOfPassengers() {
        System.out.println("Вмещает 1000 пассажиров");
    }
}

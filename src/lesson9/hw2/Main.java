package lesson9.hw2;


public class Main {
    public static void main(String[] args) {
        System.out.println("Домашняя работа:" +
                "2. Написать программу, которая демонстрирует работу полиморфизма. " +
                "Предметную область можно выбрать любую, кроме Животных и Фигур. (На подобии работы на занятии, с общими " +
                "и индивидуальными методами, полями, с “упаковкой” и “распаковкой” и демонстрацией в классе Main.\n");

        System.out.println("====================================================");
        Airplane airplane = new Airplane("Самолет", 700, 600, "Керосин");
        airplane.fly();
        airplane.move();
        airplane.foldsLandingGear();
        System.out.println(airplane);

        System.out.println("====================================================");
        Train train = new Train("Поезд", 100, 10000, "Электричесто");
        train.knockingOnTheRails();
        train.move();
        train.haveOfPassengers();
        System.out.println(train);

        System.out.println("====================================================");
        Ship ship = new Ship("Корабль", 60, 300, "Дизель");
        ship.hasDeck();
        ship.move();
        ship.haveOfPassengers();
        System.out.println(ship);

        System.out.println("====================================================");
        Transport airplane1 = new Airplane("Вертолет", 200, 4, "Керосин");
        airplane1.move();
        System.out.println(airplane1);

        System.out.println("====================================================");
        System.out.println("Работаем с животными пакетно");
        Transport[] transports = {airplane, train, ship, airplane1};
        for (Transport transport : transports) {
            System.out.println(transport);
            transport.move();
            System.out.println();

            if (transport instanceof Airplane) {
                Airplane airplaneFromArray = (Airplane) transport;
                airplaneFromArray.foldsLandingGear();
                airplaneFromArray.move();
                airplaneFromArray.haveOfPassengers();
            }
            if (transport instanceof Train) {
                Train trainFromArray = (Train) transport;
                trainFromArray.knockingOnTheRails();
                trainFromArray.move();
                trainFromArray.haveOfPassengers();
            }
            if (transport instanceof Ship) {
                Ship shipFromArray = (Ship) transport;
                shipFromArray.hasDeck();
                shipFromArray.move();
                shipFromArray.haveOfPassengers();
            }

        }

    }
}

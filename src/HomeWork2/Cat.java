package HomeWork2;

public class Cat extends Animal{
    public Cat(String type, String name, int age, int weight) {
        super("Кошка", name, age, weight);
    }

    @Override
    public void move() {
        System.out.println("Я двигаюсь - Тыгыдык Тыгыдык!");;
    }

    @Override
    public void eat() {
        System.out.println("Я ем - рыбку!");;
    }

    public void beClean() {
        System.out.println("Я постоянно умываюсь!");
    }
}

package lesson9;

public class Bird extends Animal {
    public Bird(String name, int age, double weight) {
        super("Причка", name, age, weight);
    }

    public  void fly() {
        System.out.println("Я летаю");
    }

    @Override
    public void move() {
        System.out.println("Медленно хожу на лапках");
    }

    @Override
    public void eat() {
        System.out.println("Ем зерно");
    }
}

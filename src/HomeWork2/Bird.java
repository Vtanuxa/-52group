package HomeWork2;

public class Bird extends Animal{

    public Bird(String type, String name, int age, int weight) {
        super("Птича", name, age, weight);
    }

    @Override
    public void move() {
        System.out.println("Я двигаюсь - я летаю!");
    }

    @Override
    public void eat() {
        System.out.println("Я ем - зерно!");
    }

    public void canFly() {
        System.out.println("Я могу летать!");
    }
}

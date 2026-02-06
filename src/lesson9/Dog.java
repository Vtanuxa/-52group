package lesson9;

public class Dog extends Animal {
    public Dog(String name, int age, double weight) {
        super("Пес", name, age, weight);
    }

    public  void runToBall() {
        System.out.println("Бегает за мячиком");
    }

    @Override
    public void move() {
        System.out.println("Двигается быстро");
    }

    @Override
    public void eat() {
        System.out.println("Ем собачий корм");
    }
}



package lesson9;

public class Cat extends Animal{

    public Cat(String name, int age, double weight) {
        super("Кот/Кошка", name, age, weight);
    }

    public  void lookAtQwnerWithoCntempt() {
        System.out.println("Смотрю на хоязяина с презрением как на своего раба");
    }

    @Override
    public void move() {
        System.out.println("Тыгыдык");
    }

    @Override
    public void eat() {
        System.out.println("Ем только дорогой корм");
    }

}

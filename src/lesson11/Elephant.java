package lesson11;

import lesson11.Interfaces.Soundable;

public class Elephant extends Animal implements Soundable {

    public Elephant(String name, int age, String food) {
        super("Слон", name, age, food);
    }

    @Override
    public void eat() {
        System.out.println("Ем своим хоботов травку");
    }

    @Override
    public void moveOnLegs() {
        System.out.println("Передвигаюсь очень медленно и тяжело");
    }

    @Override
    public void sound() {
        System.out.println("Издаю звук как труба");

    }
}

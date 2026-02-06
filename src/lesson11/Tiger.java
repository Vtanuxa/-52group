package lesson11;

import lesson11.Interfaces.Huntable;
import lesson11.Interfaces.Soundable;

public class Tiger extends Animal implements Soundable, Huntable {

    public Tiger(String name, int age, String food) {
        super("Тигр", name, age, food);
    }

    @Override
    public void eat() {
        System.out.println("Ем мясо");
    }

    @Override
    public void moveOnLegs() {
        System.out.println("Передвигаюсь очень быстро!");
    }

    @Override
    public void sound() {
        System.out.println("Издаю рычащий звук");

    }

    @Override
    public void hunt() {
        System.out.println("Я же дикая кошка!");

    }
}

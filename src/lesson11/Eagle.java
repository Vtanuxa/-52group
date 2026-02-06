package lesson11;

import lesson11.Interfaces.Flyable;
import lesson11.Interfaces.Huntable;
import lesson11.Interfaces.Soundable;

public class Eagle extends Animal implements Soundable, Huntable, Flyable {

    public Eagle(String name, int age, String food) {
        super("Ястреб", name, age, food);
    }

    @Override
    public void eat() {
        System.out.println("Ем падаль");
    }

    @Override
    public void moveOnLegs() {
        System.out.println("Передвигаюсь на маленьких лапках - но я быстро летаю!");
    }

    @Override
    public void sound() {
        System.out.println("Издаю ястрибиный звук");

    }

    @Override
    public void hunt() {
        System.out.println("Я охочусь на мелких животных!");
        
    }

    @Override
    public void fly() {
        System.out.println("Высоко парю в небе");
    }
}

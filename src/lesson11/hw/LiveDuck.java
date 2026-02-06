package lesson11.hw;

import lesson11.hw.interfaces.Flyable;
import lesson11.hw.interfaces.Quackable;
import lesson11.hw.interfaces.Reproducible;

public class LiveDuck extends Duck implements Quackable, Flyable, Reproducible {

    public LiveDuck(String composition, int weight, boolean isLive) {
        super("живая утка", composition, weight, isLive);
    }

    @Override
    public void swim() {
        System.out.println("Эта " + getType() + " плавает очень хорошо");
    }

    @Override
    public void fly() {
        System.out.println("Эта " + getType() + " летает очень высоко");
    }

    @Override
    public void quack() {
        System.out.println("Кря-Кря");
    }

    @Override
    public void reproduce() {
        System.out.println("Я могу сделать много маленьких утят!");
    }
}

package lesson11.hw;

import lesson11.hw.interfaces.Quackable;

public class PlushDuck extends Duck implements Quackable {

    public PlushDuck(String composition, int weight, boolean isLive) {
        super("плюшевая утка", composition, weight, isLive);
    }

    @Override
    public void swim() {
        System.out.println("Эта " + getType() + " плавает, но недолго, потому что материал: " + getComposition());
    }

    @Override
    public void quack() {
        System.out.println("Если нажать кнопку - эта " + getType() + " крякнет");

    }
}

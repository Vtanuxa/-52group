package lesson11.hw;

public class RubberDuck extends Duck {

    public RubberDuck(String composition, int weight, boolean isLive) {
        super("резиновая утка", composition, weight, isLive);
    }

    @Override
    public void swim() {
        System.out.println("Эта " + getType() + " хорошо плавает, но на одном месте, потому что материал: " + getComposition());
    }
}

package lesson11.hw;

import java.util.Objects;

public abstract class Duck {
    private final String type;
    private String composition;
    private int weight;
    private boolean isLive;

    public Duck(String type, String composition, int weight, boolean isLive) {
        this.type = type;
        this.composition = composition;
        this.weight = weight;
        this.isLive = isLive;
    }

    public abstract void swim();

    public String getType() {
        return type;
    }

    public String getComposition() {
        return composition;
    }

    public int getWeight() {
        return weight;
    }

    public boolean getIsLive() {
        return isLive;
    }

    public void setComposition(String composition) {
        this.composition = composition;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setLive(boolean isLive) {
        this.isLive = isLive;
    }

    @Override
    public String toString() {
        return String.format("Это %s. Живая?: %s. Состав - %s материал и вес: %d кг", type, isLive, composition, weight);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Duck duck = (Duck) o;
        return weight == duck.weight && isLive == duck.isLive && Objects.equals(type, duck.type) && Objects.equals(composition, duck.composition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, composition, weight, isLive);
    }
}

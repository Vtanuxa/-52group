package lesson9.hw1;

import java.util.Objects;

public class Shape {
    private final String type;

    public Shape(String type) {
        this.type = type;
    }

    public void calculaterArea() {
    }

    ;

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return String.format("Это %s", type);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Shape shape = (Shape) o;
        return Objects.equals(type, shape.type);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(type);
    }
}

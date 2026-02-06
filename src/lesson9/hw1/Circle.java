package lesson9.hw1;

public class Circle extends Shape {
    private int radius;

    public Circle(int radius) {
        super("Круг");
        this.radius = radius;
    }

    @Override
    public void calculaterArea() {
        double area = Math.PI * radius * radius;
        System.out.printf("Площадь круга с радиусом %d = %.2f%n", radius, area);
    }
}

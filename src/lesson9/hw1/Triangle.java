package lesson9.hw1;

public class Triangle extends Shape {
    private int height;
    private int base;

    public Triangle(int height, int base) {
        super("Треугольник");
        this.height = height;
        this.base = base;
    }

    @Override
    public void calculaterArea() {
        double area = 0.5 * (height * base);
        System.out.printf("Площадь треугольника с высотой %d и основанием %d = %.1f%n", height, base, area);
    }
}

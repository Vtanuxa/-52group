package lesson9.hw1;

public class Rectangle extends Shape{
    private int a;
    private int b;

    public Rectangle(int a, int b) {
        super("Прямоугольник");
        this.a = a;
        this.b = b;
    }

    @Override
    public void calculaterArea() {
         int area = a * b;
        System.out.printf("Площадь прямоугольника со сторонами %d и %d = %d", a, b, area);
    }
}

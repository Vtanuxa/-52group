package lesson9.hw1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Домашняя работа:" +
                "1. Создайте абстрактный класс Shape с абстрактным методом calculateArea(). Затем создайте классы-наследники " +
                "Circle, Rectangle и Triangle, реализующие этот метод для вычисления площади соответствующих фигур. " +
                "Продемонстрировать реализацию в Main классе.\n" +
                "2. Написать программу, которая демонстрирует работу полиморфизма. " +
                "Предметную область можно выбрать любую, кроме Животных и Фигур. (На подобии работы на занятии, с общими " +
                "и индивидуальными методами, полями, с “упаковкой” и “распаковкой” и демонстрацией в классе Main.\n");

        System.out.println("====================================================");
        System.out.println("Чтобы вычислить площадь круга, введите его радиус: ");
        Scanner scanner = new Scanner(System.in);
        int radius = scanner.nextInt();
        Circle circle = new Circle(radius);
        circle.calculaterArea();
        System.out.println();

        System.out.println("====================================================");
        System.out.println("Чтобы вычислить площадь прямоугольника, введите его длину: ");
        int a = scanner.nextInt();
        System.out.println("Введите его ширину: ");
        int b = scanner.nextInt();
        Rectangle rectangle = new Rectangle(a, b);
        rectangle.calculaterArea();
        System.out.println();

        System.out.println("====================================================");
        System.out.println("Чтобы вычислить площадь треугольника, введите его высоту: ");
        int height = scanner.nextInt();
        System.out.println("Введите его основание: ");
        int base = scanner.nextInt();
        Triangle triangle = new Triangle(height, base);
        triangle.calculaterArea();
    }
    //Задание 2
}

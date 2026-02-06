package HomeWork;

import java.util.Scanner;

public class Figure {
    public static void main(String[] args) {

        boolean isContune = true;
        while (isContune) {

            System.out.println("\nДобро пожаловать!");
            System.out.println("Выбирите фигуру!");
            System.out.println("Треугольник - введите 1");
            System.out.println("Трапеция - введите 2");
            System.out.println("Круг - введите 3");
            System.out.println("Квадрат - введите 4");

            Scanner scanner = new Scanner(System.in);
            int number = scanner.nextInt();

            if (number == 1) {
                System.out.println("Вы выбрали треугольник!");
                System.out.println("Введите длину для треугольника: ");
                int a = scanner.nextInt();
                System.out.println("Введите вторую длину для треугольника");
                int b = scanner.nextInt();
                System.out.println("Ну и третью - последнюю");
                int c = scanner.nextInt();
                int perimetr = Math.calculateTri(a, b, c);
                System.out.println("Периметр треугольника: " + perimetr);
            }
            else if (number == 2) {
                System.out.println("Вы выбрали Трапецию");
                System.out.println("Введите 1 -ую сторону");
                int a = scanner.nextInt();
                System.out.println("Введите вторую сторону");
                int b = scanner.nextInt();
                System.out.println("Введите третью сторону");
                int c = scanner.nextInt();
                System.out.println("Введите четвертую сторону");
                int d = scanner.nextInt();
                int perimetr = Math.calculateSquare(a, b, c, d);
                System.out.println("Периметр трапеции равен: " + perimetr);
            }
            else if (number == 3) {
                System.out.println("Вы выбрали Круг");
                System.out.println("Введите радиус круга");
                int radius = scanner.nextInt();
                double perimetr = Math.calculateCircle(radius);
                System.out.printf("Периметр круга равен: %.2f", perimetr);
            }
            else if (number == 0) {
                isContune = false;
                System.out.println("Всего доброго!");

            } else {
            System.out.println("Этой фигуры у нас нет");
        }
        }

    }
}

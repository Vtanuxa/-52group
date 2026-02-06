package lesson5;

import java.util.Scanner;

import static lesson5.MathUtil.calculateTrianglePerimeter;

public class FigurePerimeterCalculator {
    public static void main(String[] args) {
        System.out.println("Добрый день! Я калькулятор периметров");

        boolean isNeedContinue = true;
        while (isNeedContinue) {
            System.out.println("\nВыберите фигуру по которому вы хотите посчитать периметр: ");
            System.out.println("1 - Треугольник");
            System.out.println("2 - Квадрат");
            System.out.println("3 - Круг");
            System.out.println("4 - Трапеция");
            System.out.println("5 - Овал");
            System.out.println("0 - Выход");

        //Scanner - java класс, который имеет фукционал работы с консолью на чтение и запись
        //Есть 2 режима, режим указывается при создании
        // - IN - читаем из консоли
        // - OUT - пишем в консоль

        Scanner scanner = new Scanner(System.in);
        int userChoice = scanner.nextInt();


        if (userChoice == 1) {
            System.out.println("Введите сторону а: ");
            int a = scanner.nextInt();
            System.out.println("Введите сторону b: ");
            int b = scanner.nextInt();
            System.out.println("Введите сторону c: ");
            int c = scanner.nextInt();
            int perimetr = MathUtils.calculateTrianglePerimetr(a, b, c);
            System.out.println("Периметр треугольника равен: " + perimetr);

        } else if (userChoice == 2) {
            System.out.println("Введите сторону а: ");
            int a = scanner.nextInt();
            System.out.println("Введите сторону b: ");
            int b = scanner.nextInt();
            int perimetr = MathUtils.calculateSquarePerimetr(a, b);
            System.out.println("Периметр квадрата равен: " + perimetr);

        } else if (userChoice == 3) {
            System.out.println("Введите радиус круга");
            int radius = scanner.nextInt();
            double perimetr = MathUtils.calculateCirclePerimetr(radius);
            System.out.printf("Периметр круга равен: %.2f", perimetr);

        } else if (userChoice == 4) {
            System.out.println("Введите сторону а: ");
            int a = scanner.nextInt();
            System.out.println("Введите сторону b: ");
            int b = scanner.nextInt();
            System.out.println("Введите сторону c: ");
            int c = scanner.nextInt();
            System.out.println("Введите сторону d: ");
            int d = scanner.nextInt();
            int perimetr = MathUtils.calculateTrapezoidPerimetr(a, b, c, d);
            System.out.println("Периметр трапеции равен: " + perimetr);

        } else if (userChoice == 5) {
            System.out.println("Введите длину овала a: ");
            int a = scanner.nextInt();
            System.out.println("Введите ширину овала b: ");
            int b = scanner.nextInt();
            double perimetr = MathUtils.calculateOvalPerimetr(a, b);
            System.out.printf("Периметр овала равен: %.2f", perimetr);

        } else if (userChoice == 0) {
            isNeedContinue = false;

        } else {
            System.out.println("Такой фигуры нет. Выбирете фигуру из списка");
        }
    }
        System.out.println("Спасибо, что воспользовалтсь нашим сервисом!");
}
    }
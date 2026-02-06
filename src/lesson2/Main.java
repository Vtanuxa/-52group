package lesson2;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nЗадача 1 \"Найти сколько поместиться стульев в комнате\"");
        double weightOfTable = 4.5;
        double lengthOfTable = 7.7;
        double weightOfRoom = 4.7;
        double lengthOfRoom = 7.8;

        double areaOfTable = weightOfTable * lengthOfTable;
        double areaOfRoom = weightOfRoom * lengthOfRoom;

        int tables = (int )(areaOfRoom / areaOfTable);
        System.out.println("Кол-во столов будет равно: "+ tables + " стол");

        System.out.println("\nЗадача 2 \"Есть 3 стороны треугольника, нужно вывести разносторонний, равносторонний или " +
                "равнобедренный этот треугольник\"");
        int a = 9;
        int b = 9;
        int c = 9;

        //Пример не взаимоисключающих условий (не верный для данной задачи)
//        if (a == b && b == c && c == a) {
//            System.out.println("Треугольник равнобедренный");
//        }
//
//        if (a == b || b == c || c == a) {
//            System.out.println("Треугольник равностороний");
//        }
//
//        System.out.println("Треугольник разностороний");


        if (a == b && b == c && c == a) {
            System.out.println("Этот треугольник равнобедренный");
        } else if (a == b || b == c || c == a) {
            System.out.println("Этот треугольник равносторонний");
        }
        else {
            System.out.println("Треугольник разностороний");
        }

        System.out.println("\nЗадача 3 \"Вывести на консоль фразу \"Привет мир\" 10 раз");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");
//        System.out.println("Привет мир");

        for (int index = 0; index < 10; index = index + 1) {
            System.out.println("Привет мир");
        }

        System.out.println("\nЗадача 4 \"Напечатать в консоль все четные числа от 30 до 50 включительно\"");
        //Вариант А
        for (int i = 30; i <= 50; i = i + 2) {
            System.out.println(i);
        }

        //Вариант В
        for (int i = 30; i <= 60; i = i +1) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        System.out.println("\nЗадача 5 \"Сколько денег мы вынесем из банка, если у нас уже есть 10 млн и мы будем " +
                "печатать деньги еще 15 дней, таким образом, что сумма будет увеличиваться на 13% ежедневно.");
        double cache = 10_000_000;
        int persentOfDay = 13;

        for (int day = 1; day <= 15; day++) {
            cache = cache + cache * persentOfDay / 100;
            System.out.printf("\nПромежуточная сумма: %.2f", cache);
        }
        System.out.printf("\nИтоговая сумма: %.2f", cache);




    }
}


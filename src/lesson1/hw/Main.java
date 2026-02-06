package lesson1.hw;

public class Main {
    public static void main(String[] args) {
//Задание_1
        System.out.println("Задание_1 Рассчитать периметр квадрата со стороной 19");
        int a = 19;
        // Решение
        int perimeterSquare = 4 * a;
        System.out.println("Ответ: " + perimeterSquare);

//Задание_2
        System.out.println("Задание_2 Рассчитать периметр прямоугольника с длинной 10 и шириной 5");
        int b = 10;
        int c = 5;
        //Решение
        int perimeterRectangle = 2 * (b + c);
        System.out.println("Ответ: " + perimeterRectangle);

//Задание_3
        System.out.println("Задание_3 Рассчитать периметр трапеции со сторонами 4, 7, 9, 1");
        int d = 4;
        int e = 7;
        int f = 9;
        int g = 1;
        //Решение
        int perimeterTrapeze = d + e + f + g;
        System.out.println("Ответ: " + perimeterTrapeze);
    }
}

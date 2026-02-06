package lesson12.hw;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("""
                Домашняя работа 12
                Задание 1: Определение типов данных
                Для каждого из приведенных ниже выражений определите, к какому типу данных оно относится (примитивному или ссылочному):
                
                int x = 10;
                String str = "Hello";
                boolean isTrue = true;
                double d = 3.14;
                Integer i = new Integer(20);
                ArrayList<Integer> list = new ArrayList<>();
                char c = 'a';
                float f = 2.718f;
                """);
        System.out.println("====================================================================================");

        System.out.println("""
                Ответ к заданию 1
                int x = 10; Примитивный
                String str = "Hello"; Ссылочный
                boolean isTrue = true; Примитивный
                double d = 3.14; Примитивный
                Integer i = new Integer(20); Ссылочный
                ArrayList<Integer> list = new ArrayList<>(); Ссылочный
                char c = 'a'; Примитивный
                float f = 2.718f; Примитивный
                """);

        System.out.println("""
                Задание 2: Преобразования типов\n" +
                "Напишите код, который выполняет следующие преобразования:\n" +
                "\n" +
                "Преобразуйте целое число int в строку String.\n" +
                "Преобразуйте строку String, содержащую числовое значение, в целочисленный тип int.\n" +
                "Преобразуйте вещественное число double в целое число int с потерей дробной части.\n" +
                "*Преобразуйте массив целых чисел int[] в список ArrayList<Integer> с использованием автоупаковки.\n""");
        System.out.println("====================================================================================");

        //int в String
        int number = 100;
        String stringNumber = String.valueOf(number);
        System.out.println(number);
        System.out.println(stringNumber);

        //String в int
        String stringNum = "100";
        int intNum = Integer.parseInt(stringNum);
        System.out.println(intNum);

        //double в int
        double doubleNumber = 3.99;
        int intNumber = (int) doubleNumber;
        System.out.println(intNumber);

        //массив в список
        int[] arrayNumber = {1, 2, 3, 4, 5};
        ArrayList<Integer> integerArrayList = new ArrayList<>();
        for (int num : arrayNumber) {
            integerArrayList.add(num);
            System.out.println(num);
        }
        System.out.println();
    }
}





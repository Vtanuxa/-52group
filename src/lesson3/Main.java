package lesson3;

public class Main {
    public static void main(String[] args) {
        System.out.println("\"Задача 1. Вывести в консоль все числа от 0 до 10, кроме 2 и 5\"");
        for (int number = 0; number < 10; number++) {

            //Вариант 1
//            if (number != 2 && number != 5) {
//                System.out.println(number);
//            }

//            //Вариант 2
            if (number == 2 || number == 5) {
                continue;
            }
            System.out.println(number);
        }

//        System.out.println("\nЗадача 2. \"Выводить все дни с начала года до 15 дня в месяце, прекратить на 5 дне 6 " +
//                "месяца\"");
//        for (int month = 1; month < 13; month++) {
//            for (int day = 1; day < 31; day++) {
//                if (day >= 15) {
//                    break;
//                }
//                if (day == 5 && month == 6) {
//                    return;
//                }
//                System.out.println("Месяц " + month + " День " + day);
//            }
//        }
//        System.out.println("Работа с массивами");
//        System.out.println("\nЗадача 1 \" \"");
//
//        int [] array = new int[5];
//        array [0] = 10;
//        array [1] = 20;
//        array [2] = 30;
//        array [3] = 40;
//        array [4] = 50;
//        for (int i = 0; i < array.length; i++) {
//            System.out.println(array[i]);
//
//        }
        System.out.println("Примеры работы с массивом");

        // Создание пустого массива с числами
        System.out.println("\nСоздание пустого массива с числами");
        long[] arrayLongOfNumbers = {1, 2, 77, 888, 999, 778, 666};
        // Cчитываем значения для каждой ячейки
        for (int i = 0; i < arrayLongOfNumbers.length; i++) {
            System.out.println(arrayLongOfNumbers[i]);
            //можно достать в переменную, чтобы затем поработать с этим значением
            long number = arrayLongOfNumbers[i];
            System.out.println(number);
        }
        // Создание нового массива
        System.out.println("Создание нового массива");
        double[] array = new double[8];
        array[0] = 5.5;
        array[5] = 9.77;
        array[2] = 77.66;
        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

        System.out.println("Задача 3 \"Есть массив чисел, нужно вывести на консоль только четные числа, " +
                "в обратном порядке, все в одну строку, разделенные пробелом. Числа для массива \"" +
                "{1, 4, 2, 5, 78, 8, 4, 1, 5, 6, 98})\"");

        int[] arrayOfNumbers = {1, 4, 2, 5, 78, 8, 4, 1, 5, 6, 98};
        for (int i = arrayOfNumbers.length - 1; i >= 0; i--) {
            int number = arrayOfNumbers[i];
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }

        }




        }
    }




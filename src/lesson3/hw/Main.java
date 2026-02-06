package lesson3.hw;

public class Main {
    public static void main(String[] args) {
        System.out.println("----------------------------------------------------------------------------------------");
        System.out.println("Задача 1.\"Есть массив чисел от 1 до 30. Выводить в консоль все четные числа, кроме " + "6, 10, 14. Как только цикл дойдет до 23, остановить вывод и написать в консоль “достигнуто целевое число!\"");

        int[] arrayOfNumbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30};
        for (int i = 0; i < arrayOfNumbers.length; i++) {
            int numbers = arrayOfNumbers[i];
            if (numbers == 23) {
                System.out.println("Достигнуто целевое число!");
                break;
            }
            if (numbers % 2 == 0 && numbers != 6 && numbers != 10 && numbers != 14) {
                System.out.println(numbers);
            }
        }
        System.out.println("----------------------------------------------------------------------------------------");

        System.out.println("Задача 2.\"Вывести предложение \"Я JAVA разработчик\" наоборот (задом наперед) в одну строку\"");

        char[] letter = new char[18];
        letter[0] = 'Я';
        letter[1] = ' ';
        letter[2] = 'J';
        letter[3] = 'A';
        letter[4] = 'V';
        letter[5] = 'A';
        letter[6] = ' ';
        letter[7] = 'р';
        letter[8] = 'а';
        letter[9] = 'з';
        letter[10] = 'р';
        letter[11] = 'а';
        letter[12] = 'б';
        letter[13] = 'о';
        letter[14] = 'т';
        letter[15] = 'ч';
        letter[16] = 'и';
        letter[17] = 'к';


        for (int index = letter.length - 1; index >= 0; index--) {
            System.out.print(letter[index]);
        }

    }
}


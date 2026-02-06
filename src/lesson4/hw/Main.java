package lesson4.hw;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n //Домашнее задание:\n" +
                "1) Создать массив 6 на 6 сразу с числами (сразу с числами);\n" +
                "2) Перезаписать во все ячейки нули (0);\n" +
                "3) Вывести диагональ снизу вверх слева направо;\n" +
                "4) Вывести в шахматном порядке.");
        System.out.println("===================================================================");
        System.out.println("\n Задание_1. \"Создать массив 6 на 6 сразу с числами (сразу с числами)\"");

        int[][] arrayOfNum1 = {
                {1, 2, 3, 4, 5, 6},
                {1, 2, 3, 4, 5, 6},
                {1, 2, 3, 4, 5, 6},
                {1, 2, 3, 4, 5, 6},
                {1, 2, 3, 4, 5, 6},
                {1, 2, 3, 4, 5, 6}
        };
        //1 вариант
        for (int verticalIndex = 0; verticalIndex < arrayOfNum1.length; verticalIndex++) {
            int[] nestedArray = arrayOfNum1[verticalIndex];
            for (int horizontIndex = 0; horizontIndex < nestedArray.length; horizontIndex++) {
                System.out.print(nestedArray[horizontIndex] + " ");
            }
            System.out.println();
        }
        System.out.println("______________________________________________________________");
        System.out.println();

        //2 вариант Что бы закрепить
        for (int i = 0; i < arrayOfNum1.length; i++) {
            for (int j = 0; j < arrayOfNum1[i].length; j++) {
                System.out.print(arrayOfNum1[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("______________________________________________________________");
        System.out.println("\n Задание_2. \"Перезаписать во все ячейки нули (0)\"");

        for (int i = 0; i < arrayOfNum1.length; i++) {
            for (int j = 0; j < arrayOfNum1[i].length; j++) {
                arrayOfNum1[i][j] = 0;
                System.out.print(arrayOfNum1[i][j] + " ");
            }
            System.out.println();

        }
        System.out.println("______________________________________________________________");
        System.out.println("\n Задание_4. \"Вывести диагональ снизу вверх слева направо\"");

        for (int i = 0; i < arrayOfNum1.length; i++) {
            for (int j = arrayOfNum1[i].length - 1; j >= 0; j--) {
                arrayOfNum1[i][j] = 0;
                if (i == j) {
                    System.out.print(arrayOfNum1[j][j] + " ");
                } else {
                    System.out.print(" " + " ");
                }

            }
            System.out.println();
        }
        System.out.println("______________________________________________________________");
        System.out.println("\nЗадание_3. \"Вывести в шахматном порядке\"");

        for (int i = 0; i < arrayOfNum1.length; i++) {
            for (int j = 0; j < arrayOfNum1[i].length; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print(" ");
                }
                else  {
                    System.out.print(" 0");
                }
            }
            System.out.println();
        }
        System.out.println("______________________________________________________________");

    }
}

package lesson4;

public class Main {
    public static void main(String[] args) {
//        System.out.println("Создать пустой массив на 10 ячеек");
//        int[] emptyArray = new int[10];
//        for (int index = 0; index < emptyArray.length; index++) {
//            System.out.println(emptyArray[index]);
//        }
//
////1) Заполнить этот же массив числами от 1 до 10
//        for (int index = 0; index < emptyArray.length; index++) {
//            emptyArray[index] = index + 1;
//            System.out.println(emptyArray[index]);
//        }
////2) Есть массив цифр {3, 5, 8, 33, 55, 4, 1, 65, 36, 98}
//
//        int[] arrayNotEmpty = {3, 5, 8, 33, 55, 4, 1, 65, 36, 98};
//        for (int i = arrayNotEmpty.length - 1; i >= 0; i--) {
//
//            // а) Вывести его на консоль с обратной стороны
//            System.out.println(arrayNotEmpty[i]);
//
//            // б) только те числа, которые содержат цифру 5
//            int number = arrayNotEmpty[i];
//            String stringNumber = String.valueOf(number);
//            if (stringNumber.contains("5")) {
//                System.out.println(stringNumber);
//            }
//        }
// Двумерные массивы. Создать двумерный массив и вывести в консоль
        int[][] numbers = {
                {1,2,3},
                {3,5,6},
                {5,3,2},
                {1,4,5}
        };
        // Чтобы достать цифру 5
        System.out.println(numbers[2][1]);

        //Создание пустого двумерного массива
        int[][] numbersArray2 = new int[10][10];

        System.out.println("\nВывод всех элементов на консоль");
        // Цикл по массиву numberArray2 по вертикали сверху вниз  или по строкам
        for (int verticalIndex = 0; verticalIndex < numbersArray2.length; verticalIndex++) {
            //Достаем строку
            int[] nestedArray = numbersArray2[verticalIndex];
            //Цикл по строке слева направо по горизонтали
            for (int horizontalIndex = 0; horizontalIndex < nestedArray.length; horizontalIndex++) {
                //Печать в консоль содержимого ячейки  строки без переноса  на новую строку
                System.out.print(nestedArray[horizontalIndex] + " ");
            }
            //Перенос на новую строку
            System.out.println();

        }
    }
}

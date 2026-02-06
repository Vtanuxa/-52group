package lesson2.hw;
//Домашнее задание
//Вы хотите разместить вклад в банке на сумму 1 миллион 200 тысяч рублей
//Срок вклада 1 год
//Вам предложено 2 варианта
//Вариант 1 - с ежемесячной капитализацией по ставке 22%
//Вариант 2 - с начислением процентов в конце срока по ставке 22,5%
//1) Определить, какая сумма у вас накопится к концу сроку вклада по обоим вариантам
//2) Выбрать наиболее выгодный
//3) Вывести результаты в консоль

public class Main {
    public static void main(String[] args) {
        System.out.println("Домашнее задание");

        //1 Вариант
        double sum1 = 1_200_000;
        int persentOfYear = 22;
        double persentOfMonsh = (double) persentOfYear / 12;

        for (int month = 1; month <= 12; month++) {
            sum1 = sum1 + sum1 * persentOfMonsh / 100;
            System.out.printf("\nПромежуточная сумма \"Сумма1\": %.2f", sum1);
        }
        System.out.printf("\nИтоговая сумма \"Сумма1\": %.2f", sum1);

        //2 Вариант
        double sum2 = 1_200_000;
        double persentOfYear2 = 2.5;

        sum2 = sum2 + sum2 * persentOfYear2 / 100;
        {
            System.out.printf("\nИтоговая сумма \"Сумма2\": %.2f", sum2);
        }
        System.out.println("\n=======================================================");

        //Выбрать большую сумму
        if (sum2 > sum1) {
            System.out.println("\nСумма 2 - выгоднее");
        } else {
            System.out.println("\nБери 1 вариант!");
        }


    }
}


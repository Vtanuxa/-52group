package lesson18.hw;


import java.util.List;
import java.util.Random;
import java.util.function.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("\nСделать по 2 своих реализации каждого функционального интерфейса из изученных " +
                "(1 в виде отдельного класса, 1 в виде анонимной функции) и в Main классе реализовать использования " +
                "всех реализаций.\n");

        List<Integer> numbers = List.of(40, 789, 66, 100, 555, 10, 15555, 55, 101, 0);


        System.out.println("\nИспользуем интерфейс Predicate для вывода цифр, которые меньше 100 и делятся на 5");
        System.out.println("===================================================================================");
        PredicateNumbers predicate = new PredicateNumbers();
        for (Integer number : numbers) {
            if (predicate.test(number)) {
                System.out.println(number);
            }
        }

        System.out.println("\nИспользуем лямбда выражение (Predicate) для вывода ненулевых и четных цифр");
        System.out.println("============================================================================");
        Predicate<Integer> predicate1 = number -> number % 2 == 0 && number != 0;
        for (Integer number : numbers) {
            if (predicate1.test(number)) {
                System.out.println(number);
            }
        }

        System.out.println("\nИспользуем интерфейс Consumer для вывода цифр, что больше 100");
        System.out.println("===============================================================");
        ConsumerNumber consumer = new ConsumerNumber();
        for (Integer number : numbers) {
            consumer.accept(number);
        }

        System.out.println("\nИспользуем лямбда выражение (Consumer) для вывода цифр \"в квадрате\"");
        System.out.println("=======================================================================");
        Consumer<Integer> consumer1 = number -> System.out.println(number * number);
        for (Integer number : numbers) {
            consumer1.accept(number);
        }

        System.out.println("\nИспользуем интерфейс Supplier для вывода четных цифр");
        System.out.println("======================================================");
        Supplier<Integer> supplier = new SupplierNumber();
        for (Integer number : numbers) {
            System.out.println(supplier.get());
        }

        System.out.println("\nИспользуем лямбда выражение (Supplier) для вывода цифр в листе, увеличенную на сумму константы - 100");
        System.out.println("======================================================================================================");
        Supplier <Integer> supplier1 = () -> 100;
        for (Integer number : numbers) {
            System.out.println(supplier1.get() + number);
        }

        System.out.println("\nИспользуем интерфейс Function для перевода \"цифры в строку\"");
        System.out.println("===============================================================");
        FunctionNumToString functionNumToString = new FunctionNumToString();
        for (Integer number : numbers) {
            System.out.println(functionNumToString.apply(number));
        }

        System.out.println("\nИспользуем лямбда выражение (Function) для перевода \"цифры в строку\"");
        System.out.println("========================================================================");
        Function<Integer, String> function = number -> {
                if (number == 0) {
                    return number + " - Ноль";
                }
                if (number % 2 == 0 ) {
                    return number + " - Четное число" ;
                }
                else  {
                    return number + " - Нечетное число";
                }
        };
        for (Integer number : numbers) {
            System.out.println(function.apply(number));
        }

        System.out.println("\nИспользуем интерфейс UnaryOperator для вывода только первой цифры");
        System.out.println("===================================================================");
        UnaryOperator<Integer> unary = new UnaryOperatorNum();
        for (Integer number : numbers) {
            System.out.println("Первая цифра числа: " + number + " - " + unary.apply(number));
        }

        System.out.println("\nИспользуем лямбда выражение (UnaryOperator) для перевода положительных цифр в отрицательные");
        System.out.println("=============================================================================================");
        UnaryOperator<Integer> unary2 = number -> -Math.abs(number);
        for (Integer number : numbers) {
            System.out.println(unary2.apply(number));
        }
    }
}

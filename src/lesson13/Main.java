package lesson13;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание");

        int number = 13;
        Integer ObjectNum = number;
        System.out.println(ObjectNum);
        System.out.println(number+ObjectNum);

        double doubleNum = 3.14;
        Double ObjectDoubleNum = doubleNum;
        int intNumberFromDouble = ObjectDoubleNum.intValue();
        double doubleNum2 = doubleNum;
        System.out.println("");
    }
}

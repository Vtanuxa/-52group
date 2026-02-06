package lesson18.hw;

public class FunctionNumToString implements java.util.function.Function<Integer,String>{
    @Override
    public String apply(Integer number) {
        if (number == 0) {
            return number + " - Ноль";
        }
        if (number % 2 == 0 ) {
            return number + " - Четное число" ;
        }
        else  {
            return number + " - Нечетное число";
        }
    }
}

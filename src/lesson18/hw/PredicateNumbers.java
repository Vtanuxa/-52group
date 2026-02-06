package lesson18.hw;

import java.util.function.Predicate;

public class PredicateNumbers implements Predicate<Integer> {
    @Override
    public boolean test(Integer number) {
        if (number < 100 && number % 5 == 0) {
            return true;
         }
        if (number == 0) {
            return true;
        }
        else
             return false;
    }
}

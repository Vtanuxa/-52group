package lesson18.hw;

import java.util.function.UnaryOperator;

public class UnaryOperatorNum implements UnaryOperator<Integer> {

    @Override
    public Integer apply(Integer number) {
        int num = Math.abs(number);

        for (int i = 0; i < 13; i++) {
            if (num >= 10) {
                num /= 10;
            }
        }
        return num;
    }
}
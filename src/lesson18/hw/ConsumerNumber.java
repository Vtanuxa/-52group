package lesson18.hw;

import java.util.function.Consumer;

public class ConsumerNumber implements Consumer<Integer> {
    @Override
    public void accept(Integer number) {
        if (number > 100) {
            System.out.println(number);
        }
    }
}

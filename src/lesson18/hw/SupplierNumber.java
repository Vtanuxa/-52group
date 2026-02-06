package lesson18.hw;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierNumber implements Supplier<Integer> {
    @Override
    public Integer get() {
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            int randomNumber = random.nextInt(100);
            if (randomNumber % 2 == 0) {
                return randomNumber;
            }
        }
        return random.nextInt(100)*2;
    }
}


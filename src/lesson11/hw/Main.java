package lesson11.hw;

import lesson11.hw.interfaces.Flyable;
import lesson11.hw.interfaces.Quackable;
import lesson11.hw.interfaces.Reproducible;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("Домашняя работа 11: " +
                "Создай приложение, моделирующее поведение трех видов уток: живой, плюшевой и резиновой." +
                "Каждому виду утки присущи свои особенности, такие как способность плавать, крякать и летать. " +
                "Живые утки умеют всё это, плюс они могут размножаться. " +
                "Плюшевые утки могут только плавать и крякать, а резиновые утки лишь плавают. " +
                "Используя интерфейсы и абстрактные классы, разработай модель, которая позволит легко добавить " +
                "новые виды уток в будущем. Напиши тестовый класс Main, который создает экземпляры всех трех " +
                "видов уток и вызывает их методы.");
        System.out.println("=======================================================================================");

        LiveDuck liveDuck = new LiveDuck("кожа и перешки", 10, true);
        PlushDuck plushDuck = new PlushDuck("плюшевый", 1, false);
        RubberDuck rubberDuck = new RubberDuck("резиновый", 2, false);

        ArrayList<Duck> ducks = new ArrayList<>();
        ducks.add(liveDuck);
        ducks.add(plushDuck);
        ducks.add(rubberDuck);

        for (Duck duck : ducks) {
            duck.swim();
            if (duck instanceof Flyable) {
                Flyable flyable = (Flyable) duck;
                flyable.fly();
            }
            if (duck instanceof Quackable) {
                Quackable quackable = (Quackable) duck;
                quackable.quack();
            }
            if (duck instanceof Reproducible) {
                Reproducible reproducible = (Reproducible) duck;
                reproducible.reproduce();
            }
            System.out.println(duck);
            System.out.println();
        }
    }
}

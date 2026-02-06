package lesson11;

import lesson11.Interfaces.Flyable;
import lesson11.Interfaces.Huntable;
import lesson11.Interfaces.Soundable;

import java.util.ArrayList;

public class Main {
    //орел, слон, жираф, тигр и лебедь
    //еда, имя и возраст
     // определим, кто ест - все животные
    //определим кто охотится - орел и тигр
    // определим кто издает звуки - орел,  слон, тигр, лебедь
    //определим кто летает ? орел и лебедь
    //кто ходит ногами? - все

    public static void main(String[] args) {
        Giraffe giraffe = new Giraffe("Мелмон", 15, "листья");
        Eagle eagle = new Eagle("Игл", 10, "падаль");
        Elephant elephant = new Elephant("Элефант", 30, "листья");
        Swan swan = new Swan("Свон", 3, "хлебные крошки");
        Tiger tiger = new Tiger("Тайгер", 7, "мясо");

        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(giraffe);
        animals.add(eagle);
        animals.add(elephant);
        animals.add(swan);
        animals.add(tiger);

        for (Animal animal : animals) {
            animal.eat();
            animal.moveOnLegs();

            if (animal instanceof Flyable) {
                Flyable flyable = (Flyable) animal;
                flyable.fly();
            }
            if (animal instanceof Huntable) {
                Huntable huntable = (Huntable) animal;
                huntable.hunt();
            }
            if (animal instanceof Soundable) {
                Soundable soundable = (Soundable) animal;
                soundable.sound();
            }
            System.out.println();

        }


    }
}

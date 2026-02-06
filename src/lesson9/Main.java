package lesson9;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat ("Мурзик", 15, 10);
        cat.eat();
        cat.eat();
        cat.lookAtQwnerWithoCntempt();
        System.out.println(cat + "\n");

        Bird bird = new Bird("Птичка", 100, 50 );
        bird.eat();
        bird.fly();
        bird.fly();
        System.out.println(bird + "\n");

        Dog dog = new Dog("Шарик", 21, 10);
        dog.eat();
        dog.move();
        dog.runToBall();
        System.out.println(dog + "\n");

        Animal bird2 = new Bird("Глаша", 2, 3);
        bird2.eat();
        bird2.move();
        System.out.println(bird + "\n");

        System.out.println("Работаем с животными пакетно");
         Animal[] animals = {cat, dog, bird, bird2};
        for (Animal animal : animals) {
            System.out.println(animal);
            animal.eat();
            animal.move();
            System.out.println();

            if (animal instanceof Cat) {
                Cat catFromArray = (Cat) animal;
                catFromArray.lookAtQwnerWithoCntempt();
                catFromArray.move();
            }

            if (animal instanceof Dog) {
                Dog dogFromArray = (Dog) animal;
                dogFromArray.runToBall();
            }

            if (animal instanceof Bird) {
                Bird birdFromArray = (Bird) animal;
                birdFromArray.fly();
            }

        }

    }
}

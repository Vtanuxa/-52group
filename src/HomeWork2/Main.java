package HomeWork2;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("Кошка", "Мурка", 10, 20);
        System.out.println(cat);
        cat.eat();
        cat.move();
        cat.beClean();
        System.out.println();

        Bird bird = new Bird("Птица", "Каркуша", 2, 5);
        System.out.println(bird);
        bird.eat();
        bird.move();
        bird.canFly();
        System.out.println();

        Dog dog = new Dog("Собака", "Барбос", 5, 30);
        System.out.println(dog);
        dog.move();
        dog.eat();
        dog.bite();
        System.out.println();

        Animal cat1 = new Cat("Манул", "Большая кошка", 3, 50);
        System.out.println(cat1);
        cat1.move();
        cat1.eat();

        Animal[] animals = {cat, dog, bird, cat1};
        for (Animal animal : animals) {
            System.out.println(animal);
            animal.eat();
            animal.move();
        }

    }
}

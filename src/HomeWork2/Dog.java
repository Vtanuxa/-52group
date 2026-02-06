package HomeWork2;
//Ctrl + H - сделать замену
public class Dog extends Animal {

    public Dog(String type, String name, int age, int weight) {
        super(type, name, age, weight);
    }

    @Override
    public void move() {
        System.out.println("Я двигаюсь и виляю хвостом когда вижу хозяина");;
    }

    @Override
    public void eat() {
        System.out.println("Я ем - кость!");;
    }
    public void bite() {
        System.out.println("Я кусаюсь!");
    }
}

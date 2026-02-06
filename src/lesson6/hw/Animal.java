package lesson6.hw;

import java.util.Objects;

public class Animal {
    private int height;
    private int weight;
    private final String name;
    private final String color;
    private final int numberOfPaws;
    private String favoriteFood;

    public Animal(int height, int weight, String name, String color, int numberOfPaws, String favoriteFood) {
        this.height = height;
        this.weight = weight;
        this.name = name;
        this.color = color;
        this.numberOfPaws = numberOfPaws;
        this.favoriteFood = favoriteFood;
    }

    public void toSpeakAnimal() {
        System.out.println("Меня зовут " + name + "! Я очень люблю " + favoriteFood + ". И у меня " + getNumberOfPaws()
                + " лапки!");
    }


    public void setWeight(int weight) {
        this.weight = weight;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setFavoriteFood(String favoriteFood) {
        this.favoriteFood = favoriteFood;
    }


    public int getWeight() {
        return weight;
    }

    public int getHeight() {
        return height;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public String getFavoriteFood() {
        return favoriteFood;
    }

    public int getNumberOfPaws() {
        return numberOfPaws;
    }

    @Override
    public String toString() {
        return "Animals{" +
                "height=" + height +
                ", weight=" + weight +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", numberOfPaws=" + numberOfPaws +
                ", favoriteFood='" + favoriteFood + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Animal animal = (Animal) o;
        return height == animal.height && weight == animal.weight && numberOfPaws == animal.numberOfPaws && Objects.equals(name, animal.name) && Objects.equals(color, animal.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(height, weight, name, color, numberOfPaws);
    }
}


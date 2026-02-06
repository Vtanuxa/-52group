package lesson6;

public class Student {
    private final String snils;
    private String name;
    private int age;
    private int course;

    public Student(String snils, String name, int age, int course) {
        this.snils = snils;
        this.name = name;
        this.age = age;
        this.course = course;
    }


    public static void toStudy() {
        System.out.println("Я учусь");
    }

    public static void toTryToMeet() {
        System.out.println("Привет! Меня зовут...А тебя?");
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public int getCourse() {
        return course;
    }

    public String getName() {
        return name;
    }
}



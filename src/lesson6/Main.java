package lesson6;

import javax.swing.text.html.parser.TagElement;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("111-111-111 11", "Алина", 21, 3);
        Student student2 = new Student("222-222-222 22", "Олег", 21, 4);
        System.out.println();
        student1.setAge(25);
        student1.setCourse(4);
        student2.setName("Гриша");
        System.out.println("Студент по имени " + student1.getName() + " поступил(а) в институт");

    }
}

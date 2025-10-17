package Daria_Mautzhanova_SRS;

import java.util.ArrayList;
import java.util.List;

public class school {
    private List<student> spisok = new ArrayList<>();

    public void addStudent(String name, int age) {
        try {
            student s = new student(name, age);
            spisok.add(s);
            System.out.println("Добавлен: " + s);
        } catch (invalidAgeException e) {
            System.out.println("Не удалось добавить: " + e.getMessage());
        }
    }

    public void showAll() {
        System.out.println("\nСписок студентов:");
        for (student s : spisok) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        school sh = new school();
        sh.addStudent("Erlan", 20);
        sh.addStudent("Ainur", 17);
        sh.addStudent("Daniyar", 19);
        sh.addStudent("Daria", 21);
        sh.addStudent("Maksat", 16);
        sh.addStudent("Alina", 22);
        sh.addStudent("Nurlan", 18);

        sh.showAll();
    }
}


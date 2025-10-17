package Daria_Mautzhanova_SRS;

public class student {
    private String name;
    private int age;

    public student(String name, int age) throws invalidAgeException {
        if (age < 18) {
            throw new invalidAgeException("Ошибка: возраст студента должен быть не меньше 18 лет.");
        }
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Имя: " + name + ", Возраст: " + age;
    }
}

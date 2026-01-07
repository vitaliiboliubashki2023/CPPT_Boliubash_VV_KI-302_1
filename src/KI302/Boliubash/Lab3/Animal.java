package KI302.Boliubash.Lab3;

/**
 * Абстрактний клас, що представляє загальну тварину.
 * Використовується як суперклас для лабораторної №3.
 */
public abstract class Animal {

    protected String name;
    public final int age;

   
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Абстрактний метод, який має реалізувати кожна тварина.
     *
     * @return звук тварини
     */
    public abstract String makeSound();

    /**
     * Повертає інформацію про тварину.
     *
     * @return рядок з описом
     */
    public String getInfo() {
        return "Ім'я: " + name + ", вік: " + age;
    }
}

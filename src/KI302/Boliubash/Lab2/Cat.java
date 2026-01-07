package KI302.Boliubash.Lab2;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Клас, що описує кота.
 * Містить поля, конструктори, методи та веде лог у файл.
 */
public class Cat {
    private String name;
    private int age;
    private Body body;
    private Tail tail;
    private Fur fur;
    private FileWriter logWriter;

    /**
     * Конструктор за замовчуванням
     */
    public Cat() {
        this("Безіменний", 1, new Body(), new Tail(), new Fur());
    }

    /**
     * Повний конструктор
     */
    public Cat(String name, int age, Body body, Tail tail, Fur fur) {
        this.name = name;
        this.age = age;
        this.body = body;
        this.tail = tail;
        this.fur = fur;

        try {
            // 🔹 Створюємо директорію, якщо її немає
            File logDir = new File("Група/Болюбаш/Lab2");
            if (!logDir.exists()) {
                logDir.mkdirs();
            }

            // 🔹 Відкриваємо файл для логування
            File logFile = new File(logDir, "cat_log.txt");
            logWriter = new FileWriter(logFile, true);

            log("Кіт створений: " + name);
        } catch (IOException e) {
            System.err.println("Помилка відкриття файлу логів: " + e.getMessage());
        }
    }

    // ======= Методи =======

    private void log(String message) {
        try {
            if (logWriter != null) {
                logWriter.write(LocalDateTime.now() + " — " + message + "\n");
                logWriter.flush();
            }
        } catch (IOException e) {
            System.err.println("Помилка запису у лог: " + e.getMessage());
        }
    }

    public void eat(String food) {
        log(name + " їсть " + food);
        System.out.println(name + " насолоджується " + food);
    }

    public void sleep() {
        log(name + " спить");
        System.out.println(name + " солодко спить...");
    }

    public void meow() {
        log(name + " нявкнув");
        System.out.println(name + ": Мяу!");
    }

    public void play() {
        log(name + " грається");
        System.out.println(name + " ганяється за клубком ниток!");
    }

    public void wash() {
        log(name + " миється");
        System.out.println(name + " вилизує свою " + fur.getColor() + " шерсть.");
    }

    public void showInfo() {
        log("Інформація про кота виведена");
        System.out.println("Ім'я: " + name);
        System.out.println("Вік: " + age);
        System.out.println("Колір шерсті: " + fur.getColor());
        System.out.println("Довжина хвоста: " + tail.getLength() + " см");
        System.out.println("Вага тіла: " + body.getWeight() + " кг");
    }

    public void grow() {
        age++;
        log(name + " став старшим. Тепер йому " + age);
    }

    public void move() {
        log(name + " рухається");
        System.out.println(name + " йде повільно та граційно.");
    }

    public void makeSound(String sound) {
        log(name + " видає звук: " + sound);
        System.out.println(name + " каже: " + sound);
    }

    /**
     * Коректне закриття лог-файлу
     */
    public void closeLog() {
        try {
            if (logWriter != null) {
                log("Роботу завершено.\n");
                logWriter.close();
            }
        } catch (IOException e) {
            System.err.println("Помилка закриття файлу логів: " + e.getMessage());
        }
    }
}

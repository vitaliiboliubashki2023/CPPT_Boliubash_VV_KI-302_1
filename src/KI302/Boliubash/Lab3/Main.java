package KI302.Boliubash.Lab3;
/**
 * Клас-драйвер для демонстрації роботи піддослідного кота.
 */
public class Main {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка
     */
    public static void main(String[] args) {

        ExperimentalCat cat = new ExperimentalCat(
                "Цибулька", 
                3, 
                "Дослідження реакції на лазерну указку"
        );

        System.out.println(cat.getInfo());
        System.out.println("Звук: " + cat.makeSound());
        System.out.println("Результат тесту: " + cat.runTest());
    }
}

package KI302.Boliubash.Lab3;

/**
 * Клас, що представляє піддослідного кота.
 * Успадковує Animal та реалізує Testable.
 */
public class ExperimentalCat extends Animal implements Testable {

    private String experimentName;

   
    public ExperimentalCat(String name, int age, String experimentName) {
        super(name, age);
        this.experimentName = experimentName;
    }

    @Override
    public String makeSound() {
        return "Мяу!";
    }

    @Override
    public String runTest() {
        return "Кіт " + name + " успішно пройшов експеримент: " + experimentName;
    }

    /**
     * Повертає інформацію про кота.
     *
     * @return рядок з описом
     */
    @Override
    public String getInfo() {
        return super.getInfo() + ", експеримент: " + experimentName;
    }
}

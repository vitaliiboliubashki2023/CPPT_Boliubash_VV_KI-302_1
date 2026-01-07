package KI302.Boliubash.Lab2;

/** Клас, що описує шерсть кота */
public class Fur {
    private String color;

    public Fur() {
        this.color = "сірий";
    }

    public Fur(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}

package KI302.Boliubash.Lab2;


/** Клас, що описує хвіст кота */
public class Tail {
    private double length;

    public Tail() {
        this.length = 25.0;
    }

    public Tail(double length) {
        this.length = length;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }
}

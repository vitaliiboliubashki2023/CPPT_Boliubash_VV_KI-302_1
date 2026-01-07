package KI302.Boliubash.Lab6;

/**
 * Клас коробки, що може бути розміщена на конвеєрі.
 */
public class Box implements Comparable<Box> {
    private int volume;

    public Box(int volume) {
        this.volume = volume;
    }

    @Override
    public int compareTo(Box other) {
        return Integer.compare(this.volume, other.volume); // порівняння за об’ємом
    }

    @Override
    public String toString() {
        return "Коробка об'ємом " + volume;
    }
}

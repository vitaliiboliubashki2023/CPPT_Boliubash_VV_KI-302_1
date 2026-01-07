package KI302.Boliubash.Lab6;

/**
 * Клас продукту, який може бути розміщений на конвеєрі.
 */
public class Product implements Comparable<Product> {
    private String name;
    private int weight;

    public Product(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    @Override
    public int compareTo(Product other) {
        return Integer.compare(this.weight, other.weight); // порівняння за вагою
    }

    @Override
    public String toString() {
        return name + " (" + weight + " кг)";
    }
}

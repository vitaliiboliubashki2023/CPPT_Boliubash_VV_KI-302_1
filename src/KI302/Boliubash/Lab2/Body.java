package KI302.Boliubash.Lab2;

/** Клас, що описує тіло кота */
public class Body {
    private double weight;

    public Body() {
        this.weight = 4.0;
    }

    public Body(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }
}


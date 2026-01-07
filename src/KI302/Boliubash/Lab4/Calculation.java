package KI302.Boliubash.Lab4;
public class Calculation {

    /**
     * Обчислює значення y = cos(x) / sin(x).
     *
     
     */
    public double calculate(double x) throws ArithmeticException {
        double sin = Math.sin(x);

        if (sin == 0.0) {
            throw new ArithmeticException("Помилка: sin(x) = 0. Ділення неможливе.");
        }

        return Math.cos(x) / sin;
    }
}

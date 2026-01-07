package KI302.Boliubash.Lab5;

public class Calculation {

    public double compute(double x) throws ArithmeticException {
        double sinX = Math.sin(x);
        if (sinX == 0) {
            throw new ArithmeticException("Ділення на нуль! sin(x) = 0.");
        }
        return Math.cos(x) / sinX;
    }
}

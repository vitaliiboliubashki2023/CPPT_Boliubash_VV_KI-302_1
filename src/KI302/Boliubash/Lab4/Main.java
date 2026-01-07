package KI302.Boliubash.Lab4;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Головний клас програми.
 * Здійснює введення даних, викликає метод обчислення
 * та записує результат у файл.
 */
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculation calc = new Calculation();

        System.out.print("Введіть x: ");
        double x = scanner.nextDouble();

        try {
            double y = calc.calculate(x);

            // Запис у файл
            writeToFile("result.txt", "x = " + x + ", y = " + y);

            System.out.println("Результат обчислення: " + y);
            System.out.println("Результат збережено у файл result.txt");

        } catch (ArithmeticException e) {
            System.out.println("Помилка під час обчислення: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Помилка запису у файл: " + e.getMessage());
        }
    }

    /**
     * Записує текст у файл.
     
     */
    public static void writeToFile(String fileName, String text) throws IOException {
        FileWriter writer = new FileWriter(fileName);
        writer.write(text);
        writer.close();
    }
}


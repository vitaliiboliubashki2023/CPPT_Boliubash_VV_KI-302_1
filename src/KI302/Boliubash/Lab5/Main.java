package KI302.Boliubash.Lab5;

import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculation calc = new Calculation();
        FileHandler fh = new FileHandler();

        try {
            System.out.print("Введіть значення x: ");
            String input = scanner.next().replace(',', '.');
            double x = Double.parseDouble(input);

            double y = calc.compute(x);
            System.out.printf("Результат: y = %.5f%n", y);

            // --- Запис у текстовий файл ---
            fh.writeText("result.txt", x, y);
            System.out.println("Текстовий результат записано у result.txt");

            // --- Зчитування з текстового файлу ---
            System.out.println("Зчитано з текстового файлу: " + fh.readText("result.txt"));

            // --- Запис у двійковий файл ---
            fh.writeBinary("result_bin.dat", x, y);
            System.out.println("Двійковий результат записано у result_bin.dat");

            // --- Зчитування з двійкового файлу ---
            double[] values = fh.readBinary("result_bin.dat");
            System.out.printf("Зчитано з двійкового файлу: x = %.5f, y = %.5f%n", values[0], values[1]);

        } catch (ArithmeticException e) {
            System.out.println("Помилка обчислення: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Помилка доступу до файлу: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Помилка формату числа!");
        } catch (Exception e) {
            System.out.println("Невідома помилка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}

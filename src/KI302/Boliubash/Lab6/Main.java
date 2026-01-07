package KI302.Boliubash.Lab6;
/**
 * Програма-драйвер для демонстрації роботи параметризованого класу Conveyor.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Конвеєр для Product ===");
        Conveyor<Product> conveyorProducts = new Conveyor<>();
        conveyorProducts.add(new Product("Молоко", 2));
        conveyorProducts.add(new Product("М'ясо", 5));
        conveyorProducts.add(new Product("Хліб", 1));

        System.out.println("Мінімальний елемент: " + conveyorProducts.findMin());

        System.out.println("\n=== Конвеєр для Box ===");
        Conveyor<Box> conveyorBoxes = new Conveyor<>();
        conveyorBoxes.add(new Box(10));
        conveyorBoxes.add(new Box(4));
        conveyorBoxes.add(new Box(20));

        System.out.println("Мінімальний елемент: " + conveyorBoxes.findMin());

        System.out.println("\nВийнятий елемент: " + conveyorBoxes.remove());
        System.out.println("Розмір конвеєра: " + conveyorBoxes.size());
    }
}

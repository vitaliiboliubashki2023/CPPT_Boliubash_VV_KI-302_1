package KI302.Boliubash.Lab2;




/**
 * Клас-драйвер для тестування класу Cat.
 */
public class CatDriver {
    public static void main(String[] args) {
        Body body = new Body(4.5);
        Tail tail = new Tail(27);
        Fur fur = new Fur("руду");

        Cat cat = new Cat("Цибулька", 3, body, tail, fur);

        cat.showInfo();
        cat.meow();
        cat.eat("рибою");
        cat.play();
        cat.move();
        cat.grow();
        cat.wash();
        cat.makeSound("Мррр~");
        cat.sleep();

        cat.closeLog(); // Коректне завершення роботи з файлом
    }
}

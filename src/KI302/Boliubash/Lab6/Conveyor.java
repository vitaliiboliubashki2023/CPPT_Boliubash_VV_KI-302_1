package KI302.Boliubash.Lab6;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * Параметризований клас, що реалізує предметну область "Конвеєр".
 * @param <T> тип елементів, що розміщуються на конвеєрі
 */
public class Conveyor<T extends Comparable<T>> {

    private LinkedList<T> items = new LinkedList<>();

    /**
     * Додає елемент на конвеєр.
     * @param element елемент, який потрібно додати
     */
    public void add(T element) {
        items.add(element);
    }

    /**
     * Видаляє перший елемент з конвеєра.
     * @return видалений елемент
     * @throws NoSuchElementException якщо конвеєр порожній
     */
    public T remove() {
        if (items.isEmpty())
            throw new NoSuchElementException("Конвеєр порожній!");

        return items.removeFirst();
    }

    /**
     * Перевіряє, чи порожній конвеєр.
     * @return true якщо порожній
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    /**
     * @return кількість елементів у контейнері
     */
    public int size() {
        return items.size();
    }

    /**
     * Пошук мінімального елемента (парний варіант).
     * @return мінімальний елемент у конвеєрі
     */
    public T findMin() {
        if (items.isEmpty())
            throw new NoSuchElementException("Конвеєр порожній!");

        T min = items.getFirst();
        for (T item : items)
            if (item.compareTo(min) < 0)
                min = item;

        return min;
    }
}


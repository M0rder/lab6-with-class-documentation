package lab6;

/**
 * Класс для хранения и управления коллекцией объектов типа Pair.
 * Представляет собой динамический массив, который автоматически расширяется
 * при добавлении новых элементов. Хранит объекты любого типа, наследующего
 * абстрактный класс Pair (например, Money или Complex).
 * Особенности реализации:
 *
 *   Начальная вместимость: 10 элементов
 *   При заполнении массива размер увеличивается на 5 элементов
 *   Поддерживает добавление элементов и вывод всех элементов
 *   Может хранить одновременно объекты разных типов-наследников Pair
 * Пример использования:
 *
 * Series series = new Series();
 * series.add(new Money(10, 50));    добавляем деньги
 * series.add(new Complex(3, 4));    добавляем комплексное число
 * series.add(new Money(5, 75));     добавляем ещё деньги
 * series.displayAll();              выводим все элементы
 *
 * @author Aleksandr Nikonov
 * @version 1.0
 * @see Pair
 * @see Money
 * @see Complex
 */
public class Series {
    private Pair[] items;
    private int size;

    /**
     * Конструктор по умолчанию.
     * Создаёт пустой список с начальной вместимостью 10 элементов.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     */
    public Series() {
        items = new Pair[10];
        size = 0;
    }

    /**
     * Добавляет новый элемент в список.
     * Если текущий массив полностью заполнен, он автоматически расширяется
     * на 5 дополнительных элементов. Новый элемент добавляется в конец списка.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param item объект типа Pair (или его наследник) для добавления
     *             (например, Money или Complex)
     */
    public void add(Pair item) {
        if (size >= items.length) {
            Pair[] newItems = new Pair[items.length + 5];
            for (int i = 0; i < items.length; i++) {
                newItems[i] = items[i];
            }
            items = newItems;
        }
        items[size] = item;
        size++;
    }

    /**
     * Выводит на экран все элементы списка с порядковыми номерами.
     * Формат вывода:
     *   Если список пуст: выводится сообщение "Список пуст."
     *   Если список не пуст: каждый элемент выводится с порядковым номером,
     *   используя метод Pair#display() соответствующего объекта
     * Пример вывода:
     * Содержимое списка
     * 1. 10 руб. 50 коп.
     * 2. 3.0 + 4.0i
     * 3. 5 руб. 75 коп.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     */
    public void displayAll() {
        if (size == 0) {
            System.out.println("Список пуст.");
            return;
        }
        System.out.println("\nСодержимое списка");
        for (int i = 0; i < size; i++) {
            System.out.print((i + 1) + ". ");
            items[i].display();
        }
    }
}
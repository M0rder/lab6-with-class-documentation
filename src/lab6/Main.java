package lab6;

/**
 * Главный класс для демонстрации работы с классами Money, Complex и Series.
 * Содержит точку входа в программу и примеры использования всех основных
 * возможностей системы:
 *   Создание объектов Money (деньги) и выполнение арифметических операций
 *   Создание объектов Complex (комплексные числа) и выполнение операций
 *   Хранение разнотипных объектов в коллекции Series
 *   Вывод результатов на экран
 *
 * @author Aleksandr Nikonov
 * @version 1.0
 * @see Money
 * @see Complex
 * @see Series
 */
public class Main {

    /**
     * Точка входа в программу.
     * Демонстрирует:
     *   Создание и отображение объектов Money
     *   Сложение и вычитание денежных сумм
     *   Создание и отображение комплексных чисел
     *   Сложение комплексных чисел
     *   Добавление разнотипных объектов в коллекцию Series
     *   Отображение всех элементов коллекции
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        // Деньги
        Money money1 = new Money(10, 50);
        Money money2 = new Money(5, 75);
        System.out.print("money1: ");
        money1.display();
        System.out.print("money2: ");
        money2.display();
        money1.add(money2);
        System.out.print("money1 + money2 = ");
        money1.display();

        Money money3 = new Money(10, 50);
        Money money4 = new Money(5, 75);
        money3.subtract(money4);
        System.out.print("money3 - money4 = ");
        money3.display();

        // Комплексные числа
        Complex c1 = new Complex(4, 5);
        Complex c2 = new Complex(2, 3);
        System.out.print("\nc1: ");
        c1.display();
        System.out.print("c2: ");
        c2.display();
        c1.add(c2);
        System.out.print("c1 + c2 = ");
        c1.display();

        // Серия
        Series series = new Series();
        series.add(new Money(100, 30));
        series.add(new Complex(1, 2));
        series.add(new Money(50, 99));
        series.displayAll();
        c1.OutTalk();
        money1.SaySomething();
    }

}

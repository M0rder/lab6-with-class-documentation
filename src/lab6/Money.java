package lab6;

/**
 * Класс для представления денежной суммы в рублях и копейках.
 * Наследует класс Pair и реализует арифметические операции
 * с денежными значениями. Автоматически нормализует копейки так,
 * чтобы их значение всегда было в диапазоне от 0 до 99.
 * Также в конце не наследуемый и уникальный метод SaySomething,
 * выводит сообщение "Мяу" в консоль
 *
 * @author Aleksandr Nikonov
 * @version 1.0
 * @see Pair
 */
public class Money extends Pair {
    private int rubles = 0;
    private int kopecks = 0;

    /**
     * Конструктор для создания объекта Money с указанной суммой.
     * После инициализации полей выполняется нормализация: если копеек больше 99,
     * они преобразуются в рубли. Отрицательные копейки также корректно обрабатываются.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param rubles  начальное количество рублей (может быть отрицательным)
     * @param kopecks начальное количество копеек (может быть отрицательным),
     *                но после нормализации будет в диапазоне 0-99)
     * @see #normalize()
     */
    public Money(int rubles, int kopecks) {
        if(rubles > 0) {
            this.rubles = rubles;
        }
        this.kopecks = kopecks;
        normalize();
    }

    /**
     * Приводит значение копеек к корректному виду (0-99).
     * Если копеек больше или равно 100, излишек переводится в рубли.
     * Если копеек отрицательное число, сумма корректируется с заёмом из рублей.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     */
    private void normalize() {
        if (kopecks >= 100) {
            rubles += kopecks / 100;
            kopecks = kopecks % 100;
        } else if (kopecks < 0) {
            int extraRubles = (Math.abs(kopecks) + 99) / 100;
            rubles -= extraRubles;
            kopecks += extraRubles * 100;
        }
    }

    /**
     * Добавляет к текущей сумме другую денежную сумму.
     * Принимает объект типа Pair, но ожидает, что это будет экземпляр
     * класса Money или его наследник. После сложения выполняется нормализация.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param other объект Money, который нужно прибавить
     * @throws ClassCastException если переданный объект не является Money
     * @see #normalize()
     */
    @Override
    public void add(Pair other) {
        Money second = (Money) other;
        this.rubles += second.rubles;
        this.kopecks += second.kopecks;
        normalize();
    }

    /**
     * Вычитает из текущей суммы другую денежную сумму.
     * Принимает объект типа Pair, но ожидает, что это будет экземпляр
     * класса Money или его наследник. После вычитания выполняется нормализация.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param other объект Money, который нужно вычесть
     * @throws ClassCastException если переданный объект не является Money
     * @see #normalize()
     */
    @Override
    public void subtract(Pair other) {
        Money second = (Money) other;
        this.rubles -= second.rubles;
        this.kopecks -= second.kopecks;
        normalize();
    }

    /**
     * Выводит текущую денежную сумму в консоль.
     * Формат вывода: "X руб. Y коп."
     * Пример вывода: 15 руб. 10 коп.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     */
    @Override
    public void display() {
        System.out.println(rubles + " руб. " + kopecks + " коп.");
    }

    /**
     * Не наследуемый и уникальный метод для класса Money
     * Выводит фразу "Мяу" в консоль
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     */
    public void SaySomething(){
        System.out.println("Мяу");
    }
}
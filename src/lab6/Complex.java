package lab6;

/**
 * Класс для представления комплексных чисел вида a + bi.
 * Наследует класс Pair и реализует арифметические операции
 * над комплексными числами. Действительная и мнимая части хранятся
 * как числа с плавающей точкой двойной точности.
 * Также в конце не наследуемый и уникальный метод OutTalk,
 * выводит сообщение "Гав" в консоль
 *
 * @author Aleksandr Nikonov
 * @version 1.0
 * @see Pair
 */
public class Complex extends Pair {
    private double real = 0;
    private double imaginary = 0;

    /**
     * Конструктор для создания объекта Complex с указанными действительной
     * и мнимой частями.
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param real      действительная часть комплексного числа
     * @param imaginary мнимая часть комплексного числа
     */
    public Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    /**
     * Добавляет к текущему комплексному числу другое комплексное число.
     * Выполняется покомпонентное сложение:
     *   Действительная часть: real = real + other.real
     *   Мнимая часть: imaginary = imaginary + other.imaginary
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param other объект Complex, который нужно прибавить
     * @throws ClassCastException если переданный объект не является экземпляром Complex
     */
    @Override
    public void add(Pair other) {
        Complex second = (Complex) other;
        this.real += second.real;
        this.imaginary += second.imaginary;
    }

    /**
     * Вычитает из текущего комплексного числа другое комплексное число.
     * Выполняется покомпонентное вычитание:
     *   Действительная часть: real = real - other.real
     *   Мнимая часть: imaginary = imaginary - other.imaginary
     *
     * @author Aleksandr Nikonov
     * @version 1.0
     * @param other объект Complex, который нужно вычесть
     * @throws ClassCastException если переданный объект не является экземпляром Complex
     */
    @Override
    public void subtract(Pair other) {
        Complex second = (Complex) other;
        this.real -= second.real;
        this.imaginary -= second.imaginary;
    }

    /**
     * Выводит комплексное число в консоль в стандартном математическом формате.
     * Формат вывода зависит от знака мнимой части:
     *   Если мнимая часть больше или равна 0: a + bi
     *   Если мнимая часть меньше 0: a - bi
     * Примеры вывода:
     *   3.0 + 4.0i (для 3 + 4i)
     *   3.0 - 2.5i (для 3 - 2.5i)
     * @author Aleksandr Nikonov
     * @version 1.0
     */
    @Override
    public void display() {
        if (imaginary >= 0) {
            System.out.println(real + " + " + imaginary + "i");
        } else {
            System.out.println(real + " - " + Math.abs(imaginary) + "i");
        }
    }
    /**
     * Не наследуемый и уникальный метод для класса Complex
     * Выводит фразу "Гав" в консоль
     * @author Aleksandr Nikonov
     * @version 1.0
     */
    public void OutTalk(){
        System.out.println("Гав");
    }

}

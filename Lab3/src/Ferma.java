import java.util.ArrayList;

/**
 * Класс для факторизации числа методом Ферма.
 */
public class Ferma {
    /** Исходное число для факторизации */
    private long number;
    /** Список найденных делителей */
    private ArrayList<Long> divisors = new ArrayList<>();

    /**
     * Конструктор класса Ferma.
     * @param number число, которое требуется разложить на множители
     */
    public Ferma(long number) {
        this.number = number;
    }

    /**
     * Запускает алгоритм факторизации методом Ферма для числа, переданного в конструктор.
     */
    public void algFerma() {
        while (number % 2 == 0) {
            divisors.add(2L);
            number /= 2;
        }
        if (Numeric.isPrime(number)) {
            divisors.add(number);
            System.out.println(divisors);
            return;
        }
        long a = (long)Math.ceil(Math.sqrt(number));
        long d, b;
        for (long i = a;; i++){
            d = i * i - number;
            if (Numeric.isSquare(d)){
                b = (long)Math.sqrt(d);
                a = i;
                break;
            }
        }
        algFerma(a + b);
        algFerma(a - b);
        System.out.println(divisors);
    }

    /**
     * Рекурсивный метод факторизации числа методом Ферма.
     * @param number число, которое требуется разложить
     */
    public void algFerma(long number) {
        while (number % 2 == 0) {
            divisors.add(2L);
            number /= 2;
        }
        if (Numeric.isPrime(number)) {
            divisors.add(number);
            return;
        }
        long a = (long)Math.ceil(Math.sqrt(number));
        long d, b;
        for (long i = a;; i++){
            d = i * i - number;
            if (Numeric.isSquare(d)){
                b = (long)Math.sqrt(d);
                a = i;
                break;
            }
        }
        algFerma(a + b);
        algFerma(a - b);
    }

}

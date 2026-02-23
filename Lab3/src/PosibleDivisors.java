import java.util.ArrayList;

/**
 * Класс для факторизации числа перебором возможных делителей.
 * Предварительно составляется список простых чисел до sqrt(числа).
 */
public class PosibleDivisors {
    /** Исходное число для факторизации */
    private long number;
    /** Список простых чисел-кандидатов в делители */
    private ArrayList<Long> divisors = new ArrayList<>();

    /**
     * Конструктор класса PosibleDivisors.
     * @param number число, которое требуется разложить на множители
     */
    public PosibleDivisors(long number) {
        this.number = number;
        devider();
    }

    /**
     * Заполняет список {@code divisors} простыми числами от 2 до sqrt(number).
     */
    private void devider() {
        for (long i = 2; i < Math.sqrt(number); i++) {
            if(Numeric.isPrime(i)){
                divisors.add(i);
            }
        }
    }

    /**
     * Выполняет факторизацию числа перебором подготовленных простых делителей.
     * Результат выводится в консоль.
     */
    public void possibleDivisors() {
        long numb = number;
        ArrayList<Long> res = new ArrayList<>();
        while (!Numeric.isPrime(numb)) {
            for (long div: divisors) {
                if (numb % div == 0) {
                    res.add(div);
                    numb /= div;
                    break;
                }
            }
        }
        res.add(numb);
        System.out.println(res);
    }
}

/**
 * Вспомогательный класс с числовыми проверками.
 */
public class Numeric {
    /**
     * Проверяет, является ли число простым.
     * @param num проверяемое число
     * @return {@code true} если число простое, иначе {@code false}
     */
    static boolean isPrime(long num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    /** Проверяет, является ли число полным квадратом.
     * @param n проверяемое число
     * @return {@code true} если число является квадратом целого числа, иначе {@code false}
     */
    static boolean isSquare (long n){
        long t = (long) Math.sqrt(n);
        return t * t == n;
    }
}

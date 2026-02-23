/**
 * Вспомогательный класс для проверки, является ли число совершенным.
 * Совершенное число равно сумме своих собственных делителей.
 */
public class PerfectNumber {
    /**
     * Проверяет, является ли переданное число совершенным, и выводит результат в консоль.
     * @param number проверяемое число (должно быть положительным)
     * @throws IllegalArgumentException если {@code number <= 0}
     */
    public static void isPerfect(long number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        }
        long sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        if (sum == number)
            System.out.println("Number " + number + " is perfect number!");
        else
            System.out.println("Number " + number + " is not perfect number!");
    }
}

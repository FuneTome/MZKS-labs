import java.util.ArrayList;

public class Euler {
    /**
     * Вычисляет и выводит список чисел, взаимно простых с заданным числом.
     * @param number число, для которого ищутся взаимно простые числа (должно быть положительным)
     */
    public static void EulerFunction(long number){
        ArrayList<Long> numbers = new ArrayList<Long>();
        for (long i = 1; i <= number; i++) {
            if (gcd(i, number) == 1){
                numbers.add(i);
            }
        }
        System.out.println("A list of natural, mutually prime numbers with " + number + ":" + numbers);
    }

    /**
     * Вычисляет наибольший общий делитель двух чисел (алгоритм Евклида).
     * @param a первое число
     * @param b второе число
     * @return НОД(a, b)
     */
    public static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
}

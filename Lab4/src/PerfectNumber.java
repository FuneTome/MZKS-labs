public class PerfectNumber {
    public static boolean isPerfect(long number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        }
        long sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum == number ? true : false;
    }
}

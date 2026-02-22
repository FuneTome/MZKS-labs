import java.util.ArrayList;

public class Euler {

    public static void EulerFunction(long number){
        ArrayList<Long> numbers = new ArrayList<Long>();
        for (long i = 1; i <= number; i++) {
            if (gcd(i, number) == 1){
                numbers.add(i);
            }
        }
        System.out.println(numbers);
    }

    public static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
}

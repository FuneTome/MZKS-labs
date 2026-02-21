public class Numeric {
    static boolean isPrime(long num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean isSquare (long n){
        long t = (long) Math.sqrt(n);
        return t * t == n;
    }
}

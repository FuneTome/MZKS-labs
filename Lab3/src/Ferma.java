import java.util.ArrayList;

public class Ferma {
    private long number;
    private ArrayList<Long> divisors = new ArrayList<>();

    public Ferma(long number) {
        this.number = number;
    }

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

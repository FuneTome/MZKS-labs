import java.util.ArrayList;

public class Eratosfen {
    private long number;
    private ArrayList<Boolean> isPrime;

    public Eratosfen(long number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        } else if (number < 2) {
            throw new IllegalArgumentException("There are no primes in the specified range.");
        } else {
            this.number = number;
            isPrime = new ArrayList<>();
            for (int i = 0; i <= number; i++) {
                isPrime.add(true);
            }
        }
    }

    public void eratosfenAlg() {
        for (int p = 2; p * p <= number; p++) {
            if (isPrime.get(p)) {
                for (int multiple = p * p; multiple <= number; multiple += p) {
                    isPrime.set(multiple, false);
                }
            }
        }
    }

    public void printPrime() {
        for (int i = 2; i <= number; i++) {
            if (isPrime.get(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

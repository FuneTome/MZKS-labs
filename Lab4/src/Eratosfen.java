public class Eratosfen {
    private long number;
    //Переделать под ArrayList из-за выхода за границы массива
    private boolean[] isPrime;

    public Eratosfen(long number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be positive");
        } else if (number < 2) {
            throw new IllegalArgumentException("There are no primes in the specified range.");
        } else {
            this.number = number;
            isPrime = new boolean[(int) number + 1];
            for (int i = 0; i <= number; i++) {
                isPrime[i] = true;
            }
        }
    }

    public void eratosfenAlg() {
        for (int p = 2; p * p <= number; p++) {
            if (isPrime[p]) {
                for (int multiple = p * p; multiple <= number; multiple += p) {
                    isPrime[multiple] = false;
                }
            }
        }
    }

    public void printPrime() {
        for (int i = 2; i <= number; i++) {
            if (isPrime[i]) {
                System.out.print(i + " ");
            }
        }
    }
}

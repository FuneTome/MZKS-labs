import java.util.ArrayList;

/**
 * Класс, реализующий решето Эратосфена для нахождения всех простых чисел до заданного числа.
 */
public class Eratosfen {
    /** Верхняя граница диапазона поиска простых чисел */
    private long number;
    /** Список флагов: true - число простое, false - составное */
    private ArrayList<Boolean> isPrime;

    /**
     * Конструктор класса Eratosfen.
     * Инициализирует список {@code isPrime} размером {@code number + 1},
     * заполняя его значениями {@code true}.
     * @param number верхняя граница поиска простых чисел (должна быть >= 2)
     * @throws IllegalArgumentException если {@code number <= 0} или {@code number < 2}
     */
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

    /**
     * Выполняет алгоритм решета Эратосфена.
     * Помечает составные числа в списке {@code isPrime}.
     */
    public void eratosfenAlg() {
        for (int p = 2; p * p <= number; p++) {
            if (isPrime.get(p)) {
                for (int multiple = p * p; multiple <= number; multiple += p) {
                    isPrime.set(multiple, false);
                }
            }
        }
    }

    /**
     * Выводит в консоль все простые числа от 2 до {@code number}.
     */
    public void printPrime() {
        System.out.println("Prime number: ");
        for (int i = 2; i <= number; i++) {
            if (isPrime.get(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ChinaTeorem {
    /** Список делителей (модулей) */
    private ArrayList<Long> divisors = new ArrayList<>();
    /** Список остатков */
    private ArrayList<Long> remains = new ArrayList<>();

    /**
     * Конструктор, считывающий списки делителей и остатков из потока ввода.
     * @param sc объект Scanner для чтения ввода
     * @throws IOException если длина списков не совпадает или ввод содержит нечисловые данные
     */
    public ChinaTeorem(Scanner sc) throws IOException {
        System.out.println("Enter the list of divisors in the row: ");
        String div = sc.nextLine();
        System.out.println("Enter the list of leftovers in the line");
        String rem = sc.nextLine();
        for (String s: div.split(" ")) { divisors.add(Long.parseLong(s)); }
        for (String s: rem.split(" ")) { remains.add(Long.parseLong(s)); }
        if (divisors.size() != remains.size()) {
            throw new IOException("Разная длина массивов");
        }
    }

    /**
     * Реализует алгоритм китайской теоремы об остатках.
     * @return наименьшее неотрицательное решение системы
     * @throws IOException если делители не являются попарно взаимно простыми
     */
    public long ChinaTeoremAlg() throws IOException {
        if (divisors.size() == 1) return divisors.get(0);
        if(checkDivisors()){
            long N = 1;
            long sum = 0;
            for (Long l : divisors) { N *= l; }
            long i = 0;
            for (Long n: divisors) {
                long N_i = N / n;
                long y = 1;
                while((N_i * y) % n != 1){
                    y++;
                }
                sum += (remains.get((int)i) * N_i * y);
                i++;
            }
            return sum % N;
        } else {
            throw new IOException("Делители не являются попарно взаимно простыми!");
        }
    }

    /**
     * Проверяет, что все делители попарно взаимно просты и больше единицы.
     * @return {@code true} если условие выполнено, иначе {@code false}
     */
    private boolean checkDivisors(){
        for (long i = 0; i < divisors.size() - 1; i++) {
            for (long j = i + 1; j < divisors.size(); j++) {
                if(Euler.gcd(divisors.get((int)i), divisors.get((int)j)) != 1
                        || divisors.get((int)i) == 1
                        || divisors.get((int)j) == 1){
                    return false;
                }
            }
        }
        return true;
    }
}

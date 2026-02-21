import java.util.ArrayList;

public class PosibleDivisors {
    private long number;
    private ArrayList<Long> divisors = new ArrayList<>();

    public PosibleDivisors(long number) {
        this.number = number;
        devider();
    }

    private void devider() {
        for (long i = 2; i < Math.sqrt(number); i++) {
            if(Numeric.isPrime(i)){
                divisors.add(i);
            }
        }
    }

    public void possibleDivisors() {
        long numb = number;
        ArrayList<Long> res = new ArrayList<>();
        while (!Numeric.isPrime(numb)) {
            for (long div: divisors) {
                if (numb % div == 0) {
                    res.add(div);
                    numb /= div;
                    break;
                }
            }
        }
        res.add(numb);
        System.out.println(res);
    }
}

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        PosibleDivisors pd = new PosibleDivisors(66781L);
        long time1 = System.currentTimeMillis();
        pd.possibleDivisors();
        long time2 = System.currentTimeMillis();

        System.out.println(time2 - time1);

        Ferma ferma = new Ferma(66781L);
        long time3 = System.currentTimeMillis();
        ferma.algFerma();
        long time4 = System.currentTimeMillis();

        System.out.println(time4 - time3);
    }
}

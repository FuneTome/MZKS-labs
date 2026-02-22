import java.time.LocalTime;
import java.util.Scanner;

import static java.time.Duration.between;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long nubmer = sc.nextLong();

        Eratosfen er = null;
        try {
            er = new Eratosfen(nubmer);
        } catch (IllegalAccessError e) {
            System.out.println(e.getMessage());
        }

        LocalTime time1 = LocalTime.now();
        er.eratosfenAlg();
        LocalTime time2 = LocalTime.now();
        System.out.println("Eratosfen time: " + between(time1, time2).getNano() / 1_000_000);
        er.printPrime();

        try {
            System.out.println(PerfectNumber.isPerfect(nubmer));
        } catch (IllegalAccessError e) {
            System.out.println(e.getMessage());
        }

    }
}

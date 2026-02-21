public class Main {
    public static void main(String[] args) {
        Eratosfen er = null;
        try {
            er = new Eratosfen(100_000_000_0L);
        } catch (IllegalAccessError e) {
            System.out.println(e.getMessage());
        }
        long time1 = System.currentTimeMillis();
        er.eratosfenAlg();
        long time2 = System.currentTimeMillis();
        System.out.println("Eratosfen time: " + (time2 - time1));
        //er.printPrime();
    }
}

public class Main {
    public static void main(String[] args) {
        long number = 36;
        Euler.EulerFunction(number);
        long a = 161;
        long b = 28;
        long[] resEvklid = Evklid.extendedGcdRec(161, 28);
        System.out.println(a + " * " + resEvklid[1] + " + "
                + b + " * " + resEvklid[2] + " = " + resEvklid[0]);
    }
}

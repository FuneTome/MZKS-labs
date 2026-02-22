public class Evklid {
    public static long[] extendedGcdRec(long a, long b) {
        if (b == 0) {
            return new long[]{Math.abs(a), 1, 0};
        } else {
            long[] vals = extendedGcdRec(b, a % b);
            long g = vals[0];
            long x1 = vals[1];
            long y1 = vals[2];
            long x = y1;
            long y = x1 - (a / b) * y1;
            return new long[]{g, x, y};
        }
    }
}

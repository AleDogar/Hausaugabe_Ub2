public class ArrayUtils {

    // 1. Maximale Zahl
    public int getMax(int[] zahlen) {
        if (zahlen == null || zahlen.length == 0) return Integer.MIN_VALUE;

        int max = zahlen[0];
        for (int i = 1; i < zahlen.length; i++) {
            if (zahlen[i] > max) {
                max = zahlen[i];
            }
        }
        return max;
    }

    // 2. Minimale Zahl
    public int getMin(int[] zahlen) {
        if (zahlen == null || zahlen.length == 0) return Integer.MAX_VALUE;

        int min = zahlen[0];
        for (int i = 1; i < zahlen.length; i++) {
            if (zahlen[i] < min) {
                min = zahlen[i];
            }
        }
        return min;
    }

    // 3. Maximale Summe von n-1 Zahlen
    public int getMaxSumVonNMinus1(int[] zahlen) {
        if (zahlen == null || zahlen.length == 0) return 0;

        int summe = 0;
        int min = zahlen[0];

        for (int i = 0; i < zahlen.length; i++) {
            summe += zahlen[i];
            if (zahlen[i] < min) min = zahlen[i];
        }

        return summe - min;
    }

    // 4. Minimale Summe von n-1 Zahlen
    public int getMinSumVonNMinus1(int[] zahlen) {
        if (zahlen == null || zahlen.length == 0) return 0;

        int summe = 0;
        int max = zahlen[0];

        for (int i = 0; i < zahlen.length; i++) {
            summe += zahlen[i];
            if (zahlen[i] > max) max = zahlen[i];
        }

        return summe - max;
    }
}

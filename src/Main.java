import java.util.Arrays;

public class Main {

    public void run() {
        int[] zahlen = {4, 8, 3, 10, 17};

        ArrayUtils arrayUtils = new ArrayUtils();

        // 1. Maximale Zahl
        int max = arrayUtils.getMax(zahlen);
        System.out.println("Maximale Zahl: " + max);

        // 2. Minimale Zahl
        int min = arrayUtils.getMin(zahlen);
        System.out.println("Minimale Zahl: " + min);

        // 3. Maximale Summe von n-1 Zahlen
        int maxSum = arrayUtils.getMaxSumVonNMinus1(zahlen);
        System.out.println("Maximale Summe von n-1 Zahlen: " + maxSum);

        // 4. Minimale Summe von n-1 Zahlen
        int minSum = arrayUtils.getMinSumVonNMinus1(zahlen);
        System.out.println("Minimale Summe von n-1 Zahlen: " + minSum);
    }

    public static void main(String[] args) {
        new Main().run();
    }
}

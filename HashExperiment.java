import java.util.*;

public class HashExperiment {

    static class Pair {
        String key;
        String value;
        Pair(String k, String v) { key = k; value = v; }
    }

    private static final int N = 1 << 20;
    private static final int EXP_SIZE = 950000;
    private static final int RUNS = 30;
    private static final int M_OPEN = 1048573;
    private static final int M_CHAIN = 200003;
    private static final double[] LOADS = {0.75, 0.80, 0.85, 0.90, 0.95};

    private static double[][] openIns = new double[LOADS.length][RUNS];
    private static double[][] openLook = new double[LOADS.length][RUNS];
    private static double[][] chainIns = new double[LOADS.length][RUNS];
    private static double[][] chainLook = new double[LOADS.length][RUNS];

    public static void main(String[] args) {
        System.out.println("4 March 2026");
        System.out.println();

        Pair[] data = generateData();

        for (int i = 0; i < LOADS.length; i++) {
            int n = (int) Math.min(LOADS[i] * M_OPEN, EXP_SIZE);

            for (int r = 0; r < RUNS; r++) {
                double[] o = runOpen(data, n);
                openIns[i][r] = o[0];
                openLook[i][r] = o[1];

                double[] c = runChain(data, n);
                chainIns[i][r] = c[0];
                chainLook[i][r] = c[1];
            }
        }

        displayTable();
    }

    private static Pair[] generateData() {
        Pair[] data = new Pair[N];
        Integer[] keys = new Integer[N];
        for (int i = 0; i < N; i++) keys[i] = i;
        Collections.shuffle(Arrays.asList(keys));
        for (int i = 0; i < N; i++)
            data[i] = new Pair(String.valueOf(keys[i]), String.valueOf(i + 1));
        return data;
    }

    private static double[] runOpen(Pair[] data, int n) {
        openHash ht = new openHash(M_OPEN);
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) ht.insert(data[i].key, data[i].value);
        long t1 = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) ht.lookup(data[i].key);
        long t2 = System.currentTimeMillis() - start;

        return new double[]{t1, t2};
    }

    private static double[] runChain(Pair[] data, int n) {
        chainedHash ht = new chainedHash(M_CHAIN);
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) ht.insert(data[i].key, data[i].value);
        long t1 = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        for (int i = 0; i < 1000; i++) ht.lookup(data[i].key);
        long t2 = System.currentTimeMillis() - start;

        return new double[]{t1, t2};
    }

    private static void displayTable() {
        System.out.println();

        System.out.println("|    | N   | Average time in seconds |");
        System.out.println("|    |     | Open hash    | Chained hash |");

        int[] sizes = {750, 800, 850, 900, 950};

        for (int i = 0; i < LOADS.length; i++) {
            double openAvg = avg(openIns[i]) / 1000.0;
            double chainAvg = avg(chainIns[i]) / 1000.0;

            System.out.printf("| Hash α = %.0f%% | %dK | %-6.2f    | %-6.2f    |%n",
                    LOADS[i] * 100,
                    sizes[i],
                    openAvg,
                    chainAvg);
        }
    }

    private static double avg(double[] a) {
        double s = 0;
        for (double v : a) s += v;
        return s / a.length;
    }
    
}
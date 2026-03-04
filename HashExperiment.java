public class Hash Experiment {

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

}
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.text.DecimalFormat;

public class timeMethods {

    // Node class
    static class Node {
        int key;
        String data;

        public Node(int k, String d) {
            key = k;
            data = d;
        }
    }

    public static void main(String[] args) {

        ArrayList<Node> list = new ArrayList<Node>();
        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader("ulysses-1.numbered"));

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.length() >= 5) {

                    String keyPart = line.substring(0, 5);
                    int key = Integer.parseInt(keyPart);
                    String data = line.substring(5).trim();

                    list.add(new Node(key, data));
                }
            }

            reader.close();
        }
        catch (IOException e) {
            System.out.println("Error reading file.");
            return;
        }
        catch (NumberFormatException e) {
            System.out.println("Error converting key.");
            return;
        }

        Node[] array = list.toArray(new Node[list.size()]);
        int n = array.length;

        DecimalFormat fiveD = new DecimalFormat("0.00000");
        DecimalFormat fourD = new DecimalFormat("0.0000");

        int repetitions = 30;
        Random rand = new Random();

        // Linear Search Timing
        double runTimeL = 0;
        double runTimeL2 = 0;

        for (int r = 0; r < repetitions; r++) {

            int key = rand.nextInt(32654) + 1;

            long start = System.nanoTime();
            linearSearch(array, key);
            long finish = System.nanoTime();

            double time = (finish - start) / 1_000_000.0;

            runTimeL += time;
            runTimeL2 += time * time;
        }

        double aveL = runTimeL / repetitions;
        double stdL = Math.sqrt(runTimeL2 - repetitions * aveL * aveL)
                      / (repetitions - 1);

        // Sorting
        Arrays.sort(array, new Comparator<Node>() {
            public int compare(Node a, Node b) {
                return a.key - b.key;
            }
        });

        // Binary Search Timing
        double runTimeB = 0;
        double runTimeB2 = 0;

        for (int r = 0; r < repetitions; r++) {

            int key = rand.nextInt(32654) + 1;

            long start = System.nanoTime();
            binarySearch(array, key);
            long finish = System.nanoTime();

            double time = (finish - start) / 1_000_000.0;

            runTimeB += time;
            runTimeB2 += time * time;
        }

        double aveB = runTimeB / repetitions;
        double stdB = Math.sqrt(runTimeB2 - repetitions * aveB * aveB)
                      / (repetitions - 1);

        System.out.println("\nStatistics");
        System.out.println("----------------------------------------");

        System.out.println("Linear Search Average:  "
                + fiveD.format(aveL) + " ms");
        System.out.println("Linear Search Std Dev:  "
                + fourD.format(stdL));

        System.out.println("Binary Search Average: "
                + fiveD.format(aveB) + " ms");
        System.out.println("Binary Search Std Dev: "
                + fourD.format(stdB));

        System.out.println("----------------------------------------");
        System.out.println("n = " + n);
        System.out.println("Repetitions = " + repetitions);
    }

    // Linear Search
    static int linearSearch(Node[] arr, int key) {

        for (int i = 0; i < arr.length; i++) {
            if (arr[i].key == key)
                return i;
        }
        return -1;
    }

    // Binary Search
    static int binarySearch(Node[] arr, int key) {

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (arr[mid].key == key)
                return mid;
            else if (arr[mid].key < key)
                low = mid + 1;
            else
                high = mid - 1;
        }

        return -1;
    }
}

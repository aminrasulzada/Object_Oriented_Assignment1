/*
Name: Amin Rasulzada
Project: Random Number Generator & Descriptive Statistics
Class: Object Oriented Anlysis & Design 
Date: 2026-02-08
*/

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Generator { 

    // EXAMPLE: class attribute + accessibility (private)
    // I keep constants private because they are internal "settings" for this class.
    private static final int RNG_JAVA_UTIL_RANDOM = 1;
    private static final int RNG_MATH_RANDOM = 2;
    private static final int RNG_THREAD_LOCAL_RANDOM = 3;


    private final Random random;
    //Constructor
    public Generator() {
        this.random = new Random(); 
    } 
    /*
     * populate(int n, int randNumGen)
     * Creates n random values in [0,1) using the selected generator.
     */
    public ArrayList<Double> populate(int n, int randNumGen) {
        ArrayList<Double> values = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            double x;

            if (randNumGen == RNG_JAVA_UTIL_RANDOM) {
                x = random.nextDouble();
            } else if (randNumGen == RNG_MATH_RANDOM) {
                x = Math.random();
            } else if (randNumGen == RNG_THREAD_LOCAL_RANDOM) {
                x = ThreadLocalRandom.current().nextDouble(0.0, 1.0);
            } else {
                // If someone passes a wrong option, I just fallback to ThreadLocalRandom.
                x = ThreadLocalRandom.current().nextDouble(0.0, 1.0);
            }

            values.add(x);
        }

        return values;
    }

    /*
     * statistics(ArrayList<Double> randomValues)
     * Returns [n, mean, sample stddev, min, max] in this exact order.
     */
    public ArrayList<Double> statistics(ArrayList<Double> randomValues) {
        int n = randomValues.size();

        double sum = 0.0;
        double min = Double.POSITIVE_INFINITY;
        double max = Double.NEGATIVE_INFINITY;

        for (double v : randomValues) {
            sum += v;
            if (v < min) min = v;
            if (v > max) max = v;
        }

        double mean = (n == 0) ? 0.0 : (sum / n);

        double varianceSum = 0.0;
        for (double v : randomValues) {
            double diff = v - mean;
            varianceSum += diff * diff;
        }

        double stddev;
        if (n <= 1) {
            stddev = 0.0;
        } else {
            stddev = Math.sqrt(varianceSum / (n - 1));
        }

        ArrayList<Double> results = new ArrayList<>(5);
        results.add((double) n);
        results.add(mean);
        results.add(stddev);
        results.add(min);
        results.add(max);

        return results;
    }

    /*
     * display(ArrayList<Double> results, boolean headerOn)
     * Prints the stats in a table format.
     */
    public void display(ArrayList<Double> results, boolean headerOn) {
       
    }

    /*
     * execute()
     * Runs all combinations (3 n values × 3 RNGs = 9 results).
     */
    public void execute() {
        // I will add implemention on looping and calling populate/statistics/display
    }

    public static void main(String[] args) {
        
        Generator g = new Generator();
        g.execute();
    }
}

/*
Name: Amin Rasulzada
Project: Random Number Generator & Descriptive Statistics
Class: Object Oriented Anlysis & Design 
Date: 2026-02-08
*/

import java.util.ArrayList;

public class Generator { 

    // EXAMPLE: class attribute + accessibility (private)
    // I keep constants private because they are internal "settings" for this class.
    private static final int RNG_JAVA_UTIL_RANDOM = 1;
    private static final int RNG_MATH_RANDOM = 2;
    private static final int RNG_THREAD_LOCAL_RANDOM = 3;

    /*
     * populate(int n, int randNumGen)
     * Creates n random values in [0,1) using the selected generator.
     */
    public ArrayList<Double> populate(int n, int randNumGen) {
        return new ArrayList<>();
    }

    /*
     * statistics(ArrayList<Double> randomValues)
     * Returns [n, mean, sample stddev, min, max] in this exact order.
     */
    public ArrayList<Double> statistics(ArrayList<Double> randomValues) {
        
        return new ArrayList<>();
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

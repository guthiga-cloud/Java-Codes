// StatisticsCalculator.java
import java.util.Arrays;

public class StatisticsCalculator {
    public static void main(String[] args) {
        int[] data = {23, 45, 12, 67, 34, 89, 45, 23, 56, 78, 34, 45};
        
        System.out.println("=== STATISTICS CALCULATOR ===");
        System.out.println("Data Set: " + Arrays.toString(data));
        System.out.println("Number of elements: " + data.length);
        
        // Mean
        int sum = 0;
        for (int num : data) {
            sum += num;
        }
        double mean = (double) sum / data.length;
        System.out.printf("\n1. Mean (Average): %.2f\n", mean);
        
        // Median
        Arrays.sort(data);
        double median;
        if (data.length % 2 == 0) {
            median = (data[data.length/2 - 1] + data[data.length/2]) / 2.0;
        } else {
            median = data[data.length/2];
        }
        System.out.println("2. Median: " + median);
        
        // Mode
        int maxCount = 0;
        int mode = data[0];
        for (int i = 0; i < data.length; i++) {
            int count = 0;
            for (int j = 0; j < data.length; j++) {
                if (data[j] == data[i]) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mode = data[i];
            }
        }
        System.out.println("3. Mode: " + mode + " (appears " + maxCount + " times)");
        
        // Range
        int range = data[data.length - 1] - data[0];
        System.out.println("4. Range: " + range);
        
        // Variance and Standard Deviation
        double variance = 0;
        for (int num : data) {
            variance += Math.pow(num - mean, 2);
        }
        variance /= data.length;
        double stdDeviation = Math.sqrt(variance);
        System.out.printf("5. Variance: %.2f\n", variance);
        System.out.printf("6. Standard Deviation: %.2f\n", stdDeviation);
    }
}

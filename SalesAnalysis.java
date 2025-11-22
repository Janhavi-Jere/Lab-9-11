import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * The SalesAnalysis class takes in data from a file, and does things like calculating avgs and total
 * sales.
 * 
 * @author Janhavi Jere :)
 * @version v1.0
 * @since 11/22/2025
 */
public class SalesAnalysis {
    public static final int WEEKS_IN_MONTH = 4;
    private double[] weeklyNumber;
    private String inputFile;
    private int lineNumber = 0;
    /**
     * This is the constructor for the class.
     * @param inputFile the input file that is being read
     */
    public SalesAnalysis(String inputFile) {
        this.inputFile = inputFile;
        weeklyNumber = new double[WEEKS_IN_MONTH];
    }

    /**
     * This method is when a checked exception is thrown, and it reads the input file by
     * proccessing each line, and stores total weekly sales.
     */
    public void processFile() throws IOException {
        File file = new File(inputFile);
        Scanner sc = new Scanner(file);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] lineArray = line.split(",");
            setArrayElement(lineArray);
        }
        sc.close();
    }

    /**
     * This method parsessales data. It also sums values to find total and stores it.
     * @param inArray Array that represents daily sales
     */
    private void setArrayElement(String[] inArray) {
        double total = 0;
        for (String value : inArray) {
            total += Double.parseDouble(value);
        }
        weeklyNumber[lineNumber] = total;
        lineNumber++;
    }

    /**
     * This method prints things like total sales, average weekly sales, min, max, etc.
     */
    public void writeOutput() {
        double totalSales = 0;
        double min = weeklyNumber[0];
        double max = weeklyNumber[0];
        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < WEEKS_IN_MONTH; i++) {
            double weeklySales = weeklyNumber[i];
            double avgDaily = weeklySales / 7.0;
            totalSales += weeklySales;

            if (weeklySales < min) {
                min = weeklySales;
                minWeek = i;
            }
            if (weeklySales > max) {
                max = weeklySales;
                maxWeek = i;
            }
            System.out.printf("Week%d Info\n", i + 1);
            System.out.printf("Total Sales: $%,.2f\n", weeklySales);
            System.out.printf("Avg Daily Sales for Week: $%,.2f\n", avgDaily);
        }
        System.out.printf("Total Sales for all Weeks: $%,.2f\n", totalSales);
        System.out.printf("Avg Weekly Sales: $%,.2f\n", totalSales / WEEKS_IN_MONTH);
        System.out.printf("Week%d had the highest amount of sales\n", maxWeek + 1);
        System.out.printf("Week%d had the lowest amount of sales\n", minWeek + 1);
    }
}

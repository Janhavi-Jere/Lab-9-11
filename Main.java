import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * The Main class is a demo class for the SalesAnalysis class, and it make sure
 * that the file is valid and runs methods of the Sales Analysis class.
 * 
 * @author Janhavi Jere :)
 * @version v1.0
 * @since 11/22/2025
 * 
 */
public class Main {
    /**
     * This is the main method that runs the SalesAnalysis class.
     */
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        String fileName;

        while (true) {
            System.out.print("Enter the path of the SalesData.txt file: ");
            fileName = input.nextLine();
            File file = new File(fileName);
            if (file.exists() && file.isFile()) {
                break;
            } else {
                System.out.println("File is not found :( Please try again.");
            }
        }
        SalesAnalysis analysis = new SalesAnalysis(fileName);
        analysis.processFile();
        analysis.writeOutput();
    }
}

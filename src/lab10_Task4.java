import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class lab10_Task4 {
    public static void main(String[] args) {
        String inputFile = "src/studentsGroup4.txt";
        String outputFile = "studentsWith5.txt";

        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            reader = new BufferedReader(new FileReader(inputFile));
            writer = new BufferedWriter(new FileWriter(outputFile));

            String line = reader.readLine();
            while (line != null) {
                if (line.endsWith("5")) {
                    writer.write(line);
                    writer.newLine();
                }
                line = reader.readLine();
            }

            System.out.println("Done! File created: " + outputFile);

        } catch (IOException e) {
            System.out.println("Something went wrong: " + e.getMessage());
        } finally {

            try {
                if (reader != null) {
                    reader.close();
                }
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing files.");
            }
            System.out.println("Program finished.");
        }
    }
}
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Processor {

    public static void main(String[] args) {

        File inputFile = new File("students.txt");

        try (Scanner scanner = new Scanner(inputFile);
             PrintWriter writer = new PrintWriter("grades_report.txt")) {

            while (scanner.hasNextLine()) {//reads files
                String line = scanner.nextLine();
                String[] parts = line.split(" ");

                try {
                    String name = parts[0];

                    int score1 = Integer.parseInt(parts[1]);
                    int score2 = Integer.parseInt(parts[2]);
                    int score3 = Integer.parseInt(parts[3]);

                    double average = (score1 + score2 + score3) / 3.0;

                    writer.println("Student: " + name + " | Average: " + average);

                } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                    System.out.println("Warning! Invalid data found, skipping line -> " + line);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: students.txt file not found.");
        } finally {
            System.out.println("Processing Complete!");
        }
    }
}
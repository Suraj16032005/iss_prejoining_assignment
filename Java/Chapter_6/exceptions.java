import java.io.*;

public class exceptions {

    // CHECKED EXCEPTION
    // throws declares that this method may throw IOException
    static void readFile() throws IOException {

        FileReader fr = new FileReader("student.txt");

        System.out.println("File opened successfully!");

        fr.close();
    }

    public static void main(String[] args) {

        //  CHECKED EXCEPTION HANDLING

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("Checked Exception: " + e);
        }
        finally {
            System.out.println("File operation completed.");
        }


        //  UNCHECKED EXCEPTION HANDLING

        try {
            int[] marks = {80, 90, 85};

            System.out.println("Fourth student's marks: " + marks[3]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unchecked Exception: " + e);
        }
        finally {
            System.out.println("Array operation completed.");
        }


        //   MANUALLY THROWING AN EXCEPTION

        try {
            int age = 16;

            if (age < 18) {
                throw new IllegalArgumentException(
                    "Student must be at least 18 years old!"
                );
            }

            System.out.println("Student is eligible.");

        }
        catch (IllegalArgumentException e) {
            System.out.println("Manual Exception: " + e.getMessage());
        }
        finally {
            System.out.println("Age verification completed.");
        }

        System.out.println("Program execution completed!");
    }
}
